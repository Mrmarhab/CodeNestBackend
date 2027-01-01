package com.codenest.backend.config;

import com.codenest.backend.entity.Article;
import com.codenest.backend.entity.ArticleSeries;
import com.codenest.backend.entity.CheatSheet;
import com.codenest.backend.entity.Language;
import com.codenest.backend.entity.LearningPath;
import com.codenest.backend.entity.LearningPhase;
import com.codenest.backend.entity.PhaseLesson;
import com.codenest.backend.entity.PlaygroundPreset;
import com.codenest.backend.entity.PracticeChallenge;
import com.codenest.backend.entity.RichLesson;
import com.codenest.backend.entity.Tutorial;
import com.codenest.backend.entity.YouTubeCourse;
import com.codenest.backend.repository.ArticleRepository;
import com.codenest.backend.repository.ArticleSeriesRepository;
import com.codenest.backend.repository.CheatSheetRepository;
import com.codenest.backend.repository.LanguageRepository;
import com.codenest.backend.repository.LearningPathRepository;
import com.codenest.backend.repository.LearningPhaseRepository;
import com.codenest.backend.repository.PhaseLessonRepository;
import com.codenest.backend.repository.PlaygroundPresetRepository;
import com.codenest.backend.repository.PracticeChallengeRepository;
import com.codenest.backend.repository.RichLessonRepository;
import com.codenest.backend.repository.TutorialRepository;
import com.codenest.backend.repository.YouTubeCourseRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.io.InputStream;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    @Value("${app.seed.enabled:true}")
    private boolean seedEnabled;

    private final ObjectMapper objectMapper;
    private final LanguageRepository languageRepository;
    private final YouTubeCourseRepository youTubeCourseRepository;
    private final ArticleRepository articleRepository;
    private final ArticleSeriesRepository articleSeriesRepository;
    private final LearningPathRepository learningPathRepository;
    private final LearningPhaseRepository learningPhaseRepository;
    private final PhaseLessonRepository phaseLessonRepository;
    private final RichLessonRepository richLessonRepository;
    private final TutorialRepository tutorialRepository;
    private final PlaygroundPresetRepository playgroundPresetRepository;
    private final PracticeChallengeRepository practiceChallengeRepository;
    private final CheatSheetRepository cheatSheetRepository;

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        if (!seedEnabled) {
            log.info("DataSeeder skipped (app.seed.enabled=false)");
            return;
        }

        seedLanguages();
        seedYouTubeCourses();
        seedArticlesAndSeries();
        seedLearningPathsAndRichLessons();
        seedTutorials();
        seedPlaygroundAssets();
    }

    private JsonNode readSeed(String filename) throws IOException {
        ClassPathResource resource = new ClassPathResource("seed/" + filename);
        try (InputStream is = resource.getInputStream()) {
            return objectMapper.readTree(is);
        }
    }

    private void seedLanguages() throws IOException {
        if (languageRepository.count() > 0) return;
        JsonNode root = readSeed("languages.json");
        for (int i = 0; i < root.size(); i++) {
            JsonNode n = root.get(i);
            languageRepository.save(Language.builder()
                    .id(n.path("id").asText())
                    .symbol(n.path("symbol").asText())
                    .name(n.path("name").asText())
                    .lessonCount(n.path("lessonCount").asInt())
                    .category(n.path("category").asText())
                    .searchTerm(n.path("searchTerm").asText())
                    .badgeClasses(n.path("badgeClasses").asText())
                    .tutorialId(n.path("tutorialId").asText())
                    .sortOrder(i)
                    .build());
        }
        log.info("Seeded {} languages", root.size());
    }

    private void seedYouTubeCourses() throws IOException {
        if (youTubeCourseRepository.count() > 0) return;
        JsonNode root = readSeed("youtubeCourses.json");
        for (int i = 0; i < root.size(); i++) {
            JsonNode n = root.get(i);
            youTubeCourseRepository.save(YouTubeCourse.builder()
                    .id(n.path("id").asText())
                    .title(n.path("title").asText())
                    .tag(n.path("tag").asText())
                    .accentClass(n.path("accentClass").asText())
                    .badgeClasses(n.path("badgeClasses").asText())
                    .description(n.path("description").asText())
                    .instructor(n.path("instructor").asText())
                    .duration(n.path("duration").asText())
                    .youtubeUrl(n.path("youtubeUrl").asText())
                    .tutorialId(n.hasNonNull("tutorialId") ? n.get("tutorialId").asText() : null)
                    .sortOrder(i)
                    .build());
        }
        log.info("Seeded {} youtube courses", root.size());
    }

    private void seedArticlesAndSeries() throws IOException {
        if (articleRepository.count() == 0) {
            JsonNode root = readSeed("articlesCatalog.json");
            for (int i = 0; i < root.size(); i++) {
                JsonNode n = root.get(i);
                articleRepository.save(Article.builder()
                        .id(n.path("id").asText())
                        .tag(n.path("tag").asText())
                        .badgeClasses(n.path("badgeClasses").asText())
                        .readTime(n.path("readTime").asText())
                        .title(n.path("title").asText())
                        .summary(n.path("summary").asText())
                        .author(n.path("author").asText())
                        .publishedDate(n.path("date").asText())
                        .bannerKey(n.hasNonNull("bannerKey") ? n.get("bannerKey").asText() : null)
                        .sections(n.path("sections"))
                        .sortOrder(i)
                        .build());
            }
            log.info("Seeded {} articles", root.size());
        }

        if (articleSeriesRepository.count() == 0) {
            JsonNode root = readSeed("articleSeries.json");
            Iterator<Map.Entry<String, JsonNode>> fields = root.fields();
            int count = 0;
            while (fields.hasNext()) {
                Map.Entry<String, JsonNode> entry = fields.next();
                JsonNode n = entry.getValue();
                if (!articleRepository.existsById(entry.getKey())) continue;
                articleSeriesRepository.save(ArticleSeries.builder()
                        .id(entry.getKey())
                        .title(n.path("title").asText())
                        .subtitle(n.path("subtitle").asText())
                        .tag(n.path("tag").asText())
                        .badgeClasses(n.path("badgeClasses").asText())
                        .chapters(n.path("chapters"))
                        .build());
                count++;
            }
            log.info("Seeded {} article series", count);
        }
    }

    private void seedLearningPathsAndRichLessons() throws IOException {
        if (learningPathRepository.count() == 0) {
            JsonNode summaries = readSeed("learningPathsSummary.json");
            Map<String, JsonNode> summaryById = new HashMap<>();
            for (JsonNode s : summaries) {
                summaryById.put(s.path("id").asText(), s);
            }

            JsonNode tracks = readSeed("learningTracks.json");
            for (int i = 0; i < tracks.size(); i++) {
                JsonNode t = tracks.get(i);
                String pathId = t.path("id").asText();
                JsonNode summary = summaryById.get(pathId);

                learningPathRepository.save(LearningPath.builder()
                        .id(pathId)
                        .slug(t.path("slug").asText())
                        .title(t.path("title").asText())
                        .shortTitle(t.path("shortTitle").asText())
                        .description(t.path("description").asText())
                        .iconKey(summary != null ? summary.path("iconKey").asText("layout") : "layout")
                        .badgeClasses(summary != null ? summary.path("badgeClasses").asText("") : "")
                        .accent(t.path("accent").asText())
                        .difficultyRange(t.path("difficultyRange").asText())
                        .estimatedDuration(t.path("estimatedDuration").asText())
                        .milestoneCount(summary != null ? summary.path("milestoneCount").asInt(12) : t.path("phases").size())
                        .introduction(t.path("introduction").asText())
                        .objectives(t.path("objectives"))
                        .prerequisites(t.path("prerequisites"))
                        .finalProject(t.path("finalProject"))
                        .sortOrder(i)
                        .build());

                for (JsonNode p : t.path("phases")) {
                    String phaseId = p.path("id").asText();
                    learningPhaseRepository.save(LearningPhase.builder()
                            .id(phaseId)
                            .pathId(pathId)
                            .phaseNumber(p.path("number").asInt())
                            .slug(p.path("slug").asText())
                            .title(p.path("title").asText())
                            .description(p.path("description").asText())
                            .difficulty(p.path("difficulty").asText())
                            .estimatedDuration(p.path("estimatedDuration").asText())
                            .assessmentTopic(p.path("assessmentTopic").asText())
                            .revisionNotes(p.path("revisionNotes"))
                            .miniProject(p.hasNonNull("miniProject") ? p.get("miniProject") : null)
                            .build());

                    for (JsonNode l : p.path("lessons")) {
                        phaseLessonRepository.save(PhaseLesson.builder()
                                .id(l.path("id").asText())
                                .phaseId(phaseId)
                                .pathId(pathId)
                                .phaseNumber(l.path("phaseNumber").asInt())
                                .lessonNumber(l.path("lessonNumber").asInt())
                                .slug(l.path("slug").asText())
                                .title(l.path("title").asText())
                                .duration(l.path("duration").asText())
                                .difficulty(l.path("difficulty").asText())
                                .hasFullContent(l.path("hasFullContent").asBoolean(false))
                                .build());
                    }
                }
            }
            log.info("Seeded {} learning tracks with phases and lessons", tracks.size());
        }

        if (richLessonRepository.count() == 0) {
            JsonNode root = readSeed("richLessons.json");
            Iterator<Map.Entry<String, JsonNode>> fields = root.fields();
            int count = 0;
            while (fields.hasNext()) {
                Map.Entry<String, JsonNode> entry = fields.next();
                JsonNode n = entry.getValue();
                richLessonRepository.save(RichLesson.builder()
                        .lessonKey(entry.getKey())
                        .pathId(n.path("pathId").asText())
                        .phaseNumber(n.path("phaseNumber").asInt())
                        .lessonNumber(n.path("lessonNumber").asInt())
                        .slug(n.path("slug").asText())
                        .title(n.path("title").asText())
                        .difficulty(n.path("difficulty").asText())
                        .readTime(n.path("readTime").asText())
                        .content(n)
                        .updatedAt(OffsetDateTime.now())
                        .build());
                count++;
            }
            log.info("Seeded {} rich lessons", count);
        }
    }

    private void seedTutorials() throws IOException {
        if (tutorialRepository.count() > 0) return;
        JsonNode root = readSeed("tutorials.json");
        for (JsonNode n : root) {
            tutorialRepository.save(Tutorial.builder()
                    .id(n.path("id").asText())
                    .slug(n.path("slug").asText())
                    .title(n.path("title").asText())
                    .shortTag(n.path("shortTag").asText())
                    .shortTagColor(n.path("shortTagColor").asText())
                    .difficulty(n.path("difficulty").asText())
                    .category(n.path("category").asText())
                    .description(n.path("description").asText())
                    .fullDescription(n.path("fullDescription").asText())
                    .lessonCount(n.path("lessonCount").asInt())
                    .duration(n.path("duration").asText())
                    .durationMinutes(n.path("durationMinutes").asInt())
                    .popularity(n.path("popularity").asInt())
                    .createdOrder(n.path("createdOrder").asInt())
                    .featured(n.path("featured").asBoolean(false))
                    .artworkKey(n.path("artworkKey").asText())
                    .defaultLessonId(n.path("defaultLessonId").asText())
                    .chapters(n.path("chapters"))
                    .lessons(n.path("lessons"))
                    .build());
        }
        log.info("Seeded {} tutorials", root.size());
    }

    private void seedPlaygroundAssets() throws IOException {
        if (playgroundPresetRepository.count() == 0) {
            JsonNode presets = readSeed("playgroundPresets.json");
            for (int i = 0; i < presets.size(); i++) {
                JsonNode n = presets.get(i);
                playgroundPresetRepository.save(PlaygroundPreset.builder()
                        .id(n.path("id").asText())
                        .label(n.path("label").asText())
                        .filename(n.path("filename").asText())
                        .language(n.path("language").asText())
                        .code(n.path("code").asText())
                        .sortOrder(i)
                        .build());
            }
            log.info("Seeded {} playground presets", presets.size());
        }

        if (practiceChallengeRepository.count() == 0) {
            JsonNode challenges = readSeed("practiceChallenges.json");
            for (int i = 0; i < challenges.size(); i++) {
                JsonNode n = challenges.get(i);
                practiceChallengeRepository.save(PracticeChallenge.builder()
                        .id(n.path("id").asText())
                        .title(n.path("title").asText())
                        .difficulty(n.path("difficulty").asText())
                        .category(n.path("category").asText())
                        .language(n.path("language").asText())
                        .duration(n.path("duration").asText())
                        .prompt(n.path("prompt").asText())
                        .starterCode(n.path("starterCode").asText())
                        .hint(n.path("hint").asText())
                        .expectedOutputContains(n.path("expectedOutputContains").asText())
                        .solution(n.path("solution").asText())
                        .sortOrder(i)
                        .build());
            }
            log.info("Seeded {} practice challenges", challenges.size());
        }

        if (cheatSheetRepository.count() == 0) {
            JsonNode sheets = readSeed("cheatSheets.json");
            for (int i = 0; i < sheets.size(); i++) {
                JsonNode n = sheets.get(i);
                cheatSheetRepository.save(CheatSheet.builder()
                        .id(n.path("id").asText())
                        .title(n.path("title").asText())
                        .language(n.path("language").asText())
                        .description(n.path("description").asText())
                        .snippet(n.path("snippet").asText())
                        .sortOrder(i)
                        .build());
            }
            log.info("Seeded {} cheat sheets", sheets.size());
        }
    }
}
