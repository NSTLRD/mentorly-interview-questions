package com.mentorly.interview.senior;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;
import static org.assertj.core.api.Assertions.assertThat;

import com.mentorly.interview.senior.modules.notifications.ShortcutIntoTransfers;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.lang.ArchRule;
import org.junit.jupiter.api.Test;

/** A modular monolith: one deployment, and boundaries that a test protects. */
class Q5ModuleBoundariesTest {

    private static final ArchRule MODULES_USE_THE_FRONT_DOOR = noClasses()
            .that().resideOutsideOfPackage("..modules.transfers..")
            .should().dependOnClassesThat()
            .resideInAPackage("..modules.transfers.internal..");

    @Test
    void noModuleUsesTheInternalsOfAnother() {
        var production = new ClassFileImporter()
                .withImportOption(new ImportOption.DoNotIncludeTests())
                .importPackages("com.mentorly.interview.senior");

        MODULES_USE_THE_FRONT_DOOR.check(production);
    }

    @Test
    void aShortcutBreaksTheBuild() {
        var shortcut = new ClassFileImporter().importClasses(ShortcutIntoTransfers.class);

        assertThat(MODULES_USE_THE_FRONT_DOOR.evaluate(shortcut).hasViolation()).isTrue();
    }
}
