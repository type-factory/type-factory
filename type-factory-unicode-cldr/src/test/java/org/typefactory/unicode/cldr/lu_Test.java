/*
 * Copyright © 2021-2026 Evan Toliopoulos (typefactory.org)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.typefactory.unicode.cldr;

import static org.typefactory.assertions.TypeFactoryAssertions.assertThat;
import static org.typefactory.assertions.TypeFactoryAssertions.assertThatExceptionOfType;
import static org.typefactory.assertions.TypeFactoryAssertions.assertThatNoException;

import java.util.MissingResourceException;
import java.util.ResourceBundle;
import java.util.regex.Pattern;
import javax.annotation.processing.Generated;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.typefactory.Subset;

/**
 * Unit tests for the Luba-Katanga language 'lu' resource bundle as defined
 * by the Unicode Common Locale Data Repository (CLDR).
 */
@Generated(
    comments = """
        This file of unit tests for the Luba-Katanga language 'lu' resource bundle is generated
        from the Unicode Common Locale Data Repository (CLDR) datasets.""",
    value = "org.typefactory:type-factory-unicode-cldr-code-generator")
class lu_Test extends root_Test {

  @Test
  void defaultConstructor_successfullyCreatesInstance() {

    final var instance = new lu();

    assertThat(instance)
        .isInstanceOf(lu.class)
        .isInstanceOf(root.class)
        .isInstanceOf(AbstractCldrResourceBundle.class)
        .isInstanceOf(ResourceBundle.class);

    assertThat(instance.resourceBundleName()).isEqualTo("org.typefactory.unicode.cldr_lu");

    assertThatNoException().isThrownBy(() -> instance.getStandardSubset());
    assertThatNoException().isThrownBy(() -> instance.getAuxiliarySubset());
    assertThatNoException().isThrownBy(() -> instance.getPunctuationSubset());
    assertThatNoException().isThrownBy(() -> instance.getDecimalDigitsSubset());

    assertThat(instance.getKeys())
        .isInstanceOf(java.util.Enumeration.class)
        .satisfies(enumeration -> {
          assertThat(enumeration.nextElement()).isEqualTo(AbstractCldrResourceBundle.STANDARD_CHARACTERS);
          assertThat(enumeration.nextElement()).isEqualTo(AbstractCldrResourceBundle.AUXILIARY_CHARACTERS);
          assertThat(enumeration.nextElement()).isEqualTo(AbstractCldrResourceBundle.PUNCTUATION_CHARACTERS);
          assertThat(enumeration.nextElement()).isEqualTo(AbstractCldrResourceBundle.DECIMAL_DIGITS);
          assertThat(enumeration.hasMoreElements()).isFalse();
        });

    assertThatNoException().isThrownBy(() -> instance.getObject(AbstractCldrResourceBundle.STANDARD_CHARACTERS));
    assertThatNoException().isThrownBy(() -> instance.getObject(AbstractCldrResourceBundle.AUXILIARY_CHARACTERS));
    assertThatNoException().isThrownBy(() -> instance.getObject(AbstractCldrResourceBundle.PUNCTUATION_CHARACTERS));
    assertThatNoException().isThrownBy(() -> instance.getObject(AbstractCldrResourceBundle.DECIMAL_DIGITS));

    assertThatExceptionOfType(MissingResourceException.class)
        .isThrownBy(() -> instance.getObject("nonexistent_key"))
        .withMessage("Cannot load locale data for key 'nonexistent_key' from resource org.typefactory.unicode.cldr_lu");
  }

  @ParameterizedTest
  @MethodSource("org.typefactory.unicode.cldr.AbstractCldrResourceBundle_Test#constructorTestArguments")
  void constructor_successfullyCreatesInstanceWithParameters(
      final Subset standardSubset,
      final Subset auxiliarySubset,
      final Subset punctuationSubset,
      final Subset decimalDigitsSubset) {

    final var instance = new lu(standardSubset, auxiliarySubset, punctuationSubset, decimalDigitsSubset);

    assertThat(instance)
        .isInstanceOf(lu.class)
        .isInstanceOf(root.class)
        .isInstanceOf(AbstractCldrResourceBundle.class)
        .isInstanceOf(ResourceBundle.class);

    assertThat(instance.resourceBundleName()).isEqualTo("org.typefactory.unicode.cldr_lu");

    assertThatNoException().isThrownBy(() -> instance.getStandardSubset());
    assertThatNoException().isThrownBy(() -> instance.getAuxiliarySubset());
    assertThatNoException().isThrownBy(() -> instance.getPunctuationSubset());
    assertThatNoException().isThrownBy(() -> instance.getDecimalDigitsSubset());

    assertThat(instance.getKeys())
        .isInstanceOf(java.util.Enumeration.class)
        .satisfies(enumeration -> {
          assertThat(enumeration.nextElement()).isEqualTo(AbstractCldrResourceBundle.STANDARD_CHARACTERS);
          assertThat(enumeration.nextElement()).isEqualTo(AbstractCldrResourceBundle.AUXILIARY_CHARACTERS);
          assertThat(enumeration.nextElement()).isEqualTo(AbstractCldrResourceBundle.PUNCTUATION_CHARACTERS);
          assertThat(enumeration.nextElement()).isEqualTo(AbstractCldrResourceBundle.DECIMAL_DIGITS);
          assertThat(enumeration.hasMoreElements()).isFalse();
        });

    assertThatNoException().isThrownBy(() -> instance.getObject(AbstractCldrResourceBundle.STANDARD_CHARACTERS));
    assertThatNoException().isThrownBy(() -> instance.getObject(AbstractCldrResourceBundle.AUXILIARY_CHARACTERS));
    assertThatNoException().isThrownBy(() -> instance.getObject(AbstractCldrResourceBundle.PUNCTUATION_CHARACTERS));
    assertThatNoException().isThrownBy(() -> instance.getObject(AbstractCldrResourceBundle.DECIMAL_DIGITS));

    assertThatExceptionOfType(MissingResourceException.class)
        .isThrownBy(() -> instance.getObject("nonexistent_key"))
        .withMessage("Cannot load locale data for key 'nonexistent_key' from resource org.typefactory.unicode.cldr_lu");

    if (standardSubset != null) assertThat(instance.getStandardSubset()).isSameAs(standardSubset);
    if (auxiliarySubset != null) assertThat(instance.getAuxiliarySubset()).isSameAs(auxiliarySubset);
    if (punctuationSubset != null) assertThat(instance.getPunctuationSubset()).isSameAs(punctuationSubset);
    if (decimalDigitsSubset != null) assertThat(instance.getDecimalDigitsSubset()).isSameAs(decimalDigitsSubset);
  }

  @ParameterizedTest
  @CsvSource(delimiter = '|', useHeadersInDisplayName = true, textBlock = """
      VALID_FROM | VALID_TO
      0x000041   | 0x000046
      0x000048   | 0x000051
      0x000053   | 0x000057
      0x000059   | 0x00005a
      0x000061   | 0x000066
      0x000068   | 0x000071
      0x000073   | 0x000077
      0x000079   | 0x00007a
      0x0000c0   | 0x0000c1
      0x0000c8   | 0x0000c9
      0x0000cc   | 0x0000cd
      0x0000d2   | 0x0000d3
      0x0000d9   | 0x0000da
      0x0000e0   | 0x0000e1
      0x0000e8   | 0x0000e9
      0x0000ec   | 0x0000ed
      0x0000f2   | 0x0000f3
      0x0000f9   | 0x0000fa
      0x000186   | 0x000186
      0x000190   | 0x000190
      0x000254   | 0x000254
      0x00025b   | 0x00025b
      """)
  void getStandardSubset_containsExpectedCodePoints(
      final int validFromCodePoint,
      final int validToCodePoint) {

    final var subset = new lu().getStandardSubset();

    assertThat(subset)
        .containsCodePoint(validFromCodePoint)
        .containsCodePoint(validToCodePoint)
        .containsCodePoint(validFromCodePoint + (validToCodePoint - validFromCodePoint) / 2);
  }

  @Test
  void getStandardSubset_toString_returnsExpectedValue() {
    final var expected = "[A-FH-QS-WYZa-fh-qs-wyzÀÁÈÉÌÍÒÓÙÚàáèéìíòóùúƆƐɔɛ]|NG|NY|PH|SHI|ng|ny|ph|shi|Ɔ̀|Ɔ́|Ɛ̀|Ɛ́|ɔ̀|ɔ́|ɛ̀|ɛ́";
    final var actual = new lu().getStandardSubset().toString();
    assertThat(actual).isEqualTo(expected);
  }

  @Test
  void getStandardSubset_toPattern_returnsExpectedValue() {
    final var expected = "[A-FH-QS-WYZa-fh-qs-wyzÀÁÈÉÌÍÒÓÙÚàáèéìíòóùúƆƐɔɛ]|NG|NY|PH|SHI|ng|ny|ph|shi|Ɔ̀|Ɔ́|Ɛ̀|Ɛ́|ɔ̀|ɔ́|ɛ̀|ɛ́";
    final var actual = new lu().getStandardSubset().toPattern();
    assertThat(actual).isEqualTo(expected);
    assertThatNoException().isThrownBy(() -> Pattern.compile(actual));
  }

  @Test
  void getStandardSubet_matchesContentsOfUnicodeSet() {

    final var subset = new lu().getStandardSubset();

    final var icu4jLocale = com.ibm.icu.util.ULocale.forLanguageTag("lu");
    final var icu4jLocaleData = com.ibm.icu.util.LocaleData.getInstance(icu4jLocale);
    final var icu4jStandardSubset = icu4jLocaleData.getExemplarSet(
        com.ibm.icu.text.UnicodeSet.ADD_CASE_MAPPINGS,
        com.ibm.icu.util.LocaleData.ES_STANDARD);

    final var subsetRangesIter = subset.ranges().iterator();
    final var icu4jRangesIter = icu4jStandardSubset.ranges().iterator();

    assertThat(subsetRangesIter.hasNext()).isEqualTo(icu4jRangesIter.hasNext());
    while (subsetRangesIter.hasNext() && icu4jRangesIter.hasNext()) {
      final var subsetRange = subsetRangesIter.next();
      final var icu4jRange = icu4jRangesIter.next();
      assertThat(subsetRange.inclusiveFrom).isEqualTo(icu4jRange.codepoint);
      assertThat(subsetRange.inclusiveTo).isEqualTo(icu4jRange.codepointEnd);
    }
    assertThat(subsetRangesIter.hasNext()).isEqualTo(icu4jRangesIter.hasNext());

    final var subsetStringsIter = subset.strings().iterator();
    final var icu4jStringsIter = icu4jStandardSubset.strings().iterator();

    assertThat(subsetStringsIter.hasNext()).isEqualTo(icu4jStringsIter.hasNext());
    while (subsetStringsIter.hasNext() && icu4jStringsIter.hasNext()) {
      final var subsetString = subsetStringsIter.next();
      final var icu4jString = icu4jStringsIter.next();
      assertThat(subsetString).isEqualTo(icu4jString);
      assertThat(subsetString).isEqualTo(icu4jString);
    }
    assertThat(subsetStringsIter.hasNext()).isEqualTo(icu4jStringsIter.hasNext());
  }


  @ParameterizedTest
  @CsvSource(delimiter = '|', useHeadersInDisplayName = true, textBlock = """
      VALID_FROM | VALID_TO
      0x000047   | 0x000047
      0x000052   | 0x000052
      0x000058   | 0x000058
      0x000067   | 0x000067
      0x000072   | 0x000072
      0x000078   | 0x000078
      """)
  void getAuxiliarySubset_containsExpectedCodePoints(
      final int validFromCodePoint,
      final int validToCodePoint) {

    final var subset = new lu().getAuxiliarySubset();

    assertThat(subset)
        .containsCodePoint(validFromCodePoint)
        .containsCodePoint(validToCodePoint)
        .containsCodePoint(validFromCodePoint + (validToCodePoint - validFromCodePoint) / 2);
  }

  @Test
  void getAuxiliarySubset_toString_returnsExpectedValue() {
    final var expected = "[GRXgrx]";
    final var actual = new lu().getAuxiliarySubset().toString();
    assertThat(actual).isEqualTo(expected);
  }

  @Test
  void getAuxiliarySubset_toPattern_returnsExpectedValue() {
    final var expected = "[GRXgrx]";
    final var actual = new lu().getAuxiliarySubset().toPattern();
    assertThat(actual).isEqualTo(expected);
    assertThatNoException().isThrownBy(() -> Pattern.compile(actual));
  }


}
