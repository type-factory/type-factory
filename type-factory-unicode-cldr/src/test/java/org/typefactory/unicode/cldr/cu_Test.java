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
 * Unit tests for the Church Slavic language 'cu' resource bundle as defined
 * by the Unicode Common Locale Data Repository (CLDR).
 */
@Generated(
    comments = """
        This file of unit tests for the Church Slavic language 'cu' resource bundle is generated
        from the Unicode Common Locale Data Repository (CLDR) datasets.""",
    value = "org.typefactory:type-factory-unicode-cldr-code-generator")
class cu_Test extends root_Test {

  @Test
  void defaultConstructor_successfullyCreatesInstance() {

    final var instance = new cu();

    assertThat(instance)
        .isInstanceOf(cu.class)
        .isInstanceOf(root.class)
        .isInstanceOf(AbstractCldrResourceBundle.class)
        .isInstanceOf(ResourceBundle.class);

    assertThat(instance.resourceBundleName()).isEqualTo("org.typefactory.unicode.cldr_cu");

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
        .withMessage("Cannot load locale data for key 'nonexistent_key' from resource org.typefactory.unicode.cldr_cu");
  }

  @ParameterizedTest
  @MethodSource("org.typefactory.unicode.cldr.AbstractCldrResourceBundle_Test#constructorTestArguments")
  void constructor_successfullyCreatesInstanceWithParameters(
      final Subset standardSubset,
      final Subset auxiliarySubset,
      final Subset punctuationSubset,
      final Subset decimalDigitsSubset) {

    final var instance = new cu(standardSubset, auxiliarySubset, punctuationSubset, decimalDigitsSubset);

    assertThat(instance)
        .isInstanceOf(cu.class)
        .isInstanceOf(root.class)
        .isInstanceOf(AbstractCldrResourceBundle.class)
        .isInstanceOf(ResourceBundle.class);

    assertThat(instance.resourceBundleName()).isEqualTo("org.typefactory.unicode.cldr_cu");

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
        .withMessage("Cannot load locale data for key 'nonexistent_key' from resource org.typefactory.unicode.cldr_cu");

    if (standardSubset != null) assertThat(instance.getStandardSubset()).isSameAs(standardSubset);
    if (auxiliarySubset != null) assertThat(instance.getAuxiliarySubset()).isSameAs(auxiliarySubset);
    if (punctuationSubset != null) assertThat(instance.getPunctuationSubset()).isSameAs(punctuationSubset);
    if (decimalDigitsSubset != null) assertThat(instance.getDecimalDigitsSubset()).isSameAs(decimalDigitsSubset);
  }

  @ParameterizedTest
  @CsvSource(delimiter = '|', useHeadersInDisplayName = true, textBlock = """
      VALID_FROM | VALID_TO
      0x000404   | 0x000407
      0x000410   | 0x00042c
      0x00042e   | 0x00042e
      0x000430   | 0x00044c
      0x00044e   | 0x00044e
      0x000454   | 0x000457
      0x000460   | 0x000463
      0x000466   | 0x000467
      0x00046a   | 0x00046b
      0x00046e   | 0x000477
      0x00047a   | 0x00047f
      0x000482   | 0x000483
      0x000487   | 0x000487
      0x002de0   | 0x002dea
      0x002dec   | 0x002ded
      0x002def   | 0x002def
      0x002df1   | 0x002df1
      0x002df4   | 0x002df4
      0x002e2f   | 0x002e2f
      0x00a640   | 0x00a641
      0x00a64a   | 0x00a64d
      0x00a656   | 0x00a657
      0x00a67d   | 0x00a67d
      0x00a67f   | 0x00a67f
      """)
  void getStandardSubset_containsExpectedCodePoints(
      final int validFromCodePoint,
      final int validToCodePoint) {

    final var subset = new cu().getStandardSubset();

    assertThat(subset)
        .containsCodePoint(validFromCodePoint)
        .containsCodePoint(validToCodePoint)
        .containsCodePoint(validFromCodePoint + (validToCodePoint - validFromCodePoint) / 2);
  }

  @Test
  void getStandardSubset_toString_returnsExpectedValue() {
    final var expected = "[Є-ЇА-ЬЮа-ьює-їѠ-ѣѦѧѪѫѮ-ѷѺ-ѿ҂◌҃◌҇◌ⷠ-◌ⷪ◌ⷬ◌ⷭ◌ⷯ◌ⷱ◌ⷴ◌ⸯꙀꙁꙊ-ꙍꙖꙗ◌꙽◌ꙿ]";
    final var actual = new cu().getStandardSubset().toString();
    assertThat(actual).isEqualTo(expected);
  }

  @Test
  void getStandardSubset_toPattern_returnsExpectedValue() {
    final var expected = "[Є-ЇА-ЬЮа-ьює-їѠ-ѣѦѧѪѫѮ-ѷѺ-ѿ҂\\u0483\\u0487\\u2de0-\\u2dea\\u2dec\\u2ded\\u2def\\u2df1\\u2df4\\u2e2fꙀꙁꙊ-ꙍꙖꙗ\\ua67d\\ua67f]";
    final var actual = new cu().getStandardSubset().toPattern();
    assertThat(actual).isEqualTo(expected);
    assertThatNoException().isThrownBy(() -> Pattern.compile(actual));
  }

  @Test
  void getStandardSubet_matchesContentsOfUnicodeSet() {

    final var subset = new cu().getStandardSubset();

    final var icu4jLocale = com.ibm.icu.util.ULocale.forLanguageTag("cu");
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
      0x00040f   | 0x00040f
      0x00045f   | 0x00045f
      0x000464   | 0x000465
      0x000468   | 0x000469
      0x00046c   | 0x00046d
      0x000480   | 0x000481
      0x000484   | 0x000484
      0x000488   | 0x000489
      0x0004a4   | 0x0004a5
      0x00200c   | 0x00200d
      0x002deb   | 0x002deb
      0x002dee   | 0x002dee
      0x002df0   | 0x002df0
      0x002df2   | 0x002df3
      0x002df5   | 0x002dff
      0x00a642   | 0x00a649
      0x00a64e   | 0x00a655
      0x00a658   | 0x00a672
      0x00a674   | 0x00a67b
      0x00a698   | 0x00a69b
      0x00a69e   | 0x00a69f
      0x00fe2e   | 0x00fe2f
      """)
  void getAuxiliarySubset_containsExpectedCodePoints(
      final int validFromCodePoint,
      final int validToCodePoint) {

    final var subset = new cu().getAuxiliarySubset();

    assertThat(subset)
        .containsCodePoint(validFromCodePoint)
        .containsCodePoint(validToCodePoint)
        .containsCodePoint(validFromCodePoint + (validToCodePoint - validFromCodePoint) / 2);
  }

  @Test
  void getAuxiliarySubset_toString_returnsExpectedValue() {
    final var expected = "[ЏџѤѥѨѩѬѭҀҁ◌҄◌҈◌҉Ҥҥ\\u200c\\u200d◌ⷫ◌ⷮ◌ⷰ◌ⷲ◌ⷳ◌ⷵ-◌ⷿꙂ-ꙉꙎ-ꙕꙘ-◌꙲◌ꙴ-◌ꙻꚘ-ꚛ◌ꚞ◌ꚟ◌︮◌︯]";
    final var actual = new cu().getAuxiliarySubset().toString();
    assertThat(actual).isEqualTo(expected);
  }

  @Test
  void getAuxiliarySubset_toPattern_returnsExpectedValue() {
    final var expected = "[ЏџѤѥѨѩѬѭҀҁ\\u0484\\u0488\\u0489Ҥҥ\\u200c\\u200d\\u2deb\\u2dee\\u2df0\\u2df2\\u2df3\\u2df5-\\u2dffꙂ-ꙉꙎ-ꙕꙘ-\\ua672\\ua674-\\ua67bꚘ-ꚛ\\ua69e\\ua69f\\ufe2e\\ufe2f]";
    final var actual = new cu().getAuxiliarySubset().toPattern();
    assertThat(actual).isEqualTo(expected);
    assertThatNoException().isThrownBy(() -> Pattern.compile(actual));
  }


  @ParameterizedTest
  @CsvSource(delimiter = '|', useHeadersInDisplayName = true, textBlock = """
      VALID_FROM | VALID_TO
      0x000021   | 0x000021
      0x000028   | 0x000029
      0x00002c   | 0x00002f
      0x00003a   | 0x00003b
      0x00003f   | 0x00003f
      0x00005f   | 0x00005f
      0x002010   | 0x002011
      0x002013   | 0x002014
      0x002e43   | 0x002e43
      0x00a673   | 0x00a673
      0x00a67e   | 0x00a67e
      """)
  void getPunctuationSubset_containsExpectedCodePoints(
      final int validFromCodePoint,
      final int validToCodePoint) {

    final var subset = new cu().getPunctuationSubset();

    assertThat(subset)
        .containsCodePoint(validFromCodePoint)
        .containsCodePoint(validToCodePoint)
        .containsCodePoint(validFromCodePoint + (validToCodePoint - validFromCodePoint) / 2);
  }

  @Test
  void getPunctuationSubset_toString_returnsExpectedValue() {
    final var expected = "[!(),-/:;?_‐‑–—⹃꙳꙾]";
    final var actual = new cu().getPunctuationSubset().toString();
    assertThat(actual).isEqualTo(expected);
  }

  @Test
  void getPunctuationSubset_toPattern_returnsExpectedValue() {
    final var expected = "[!\\(\\),-/:;\\?_‐‑–—⹃꙳꙾]";
    final var actual = new cu().getPunctuationSubset().toPattern();
    assertThat(actual).isEqualTo(expected);
    assertThatNoException().isThrownBy(() -> Pattern.compile(actual));
  }


  @ParameterizedTest
  @CsvSource(delimiter = '|', useHeadersInDisplayName = true, textBlock = """
      VALID_FROM | VALID_TO
      0x000030   | 0x000039
      """)
  void getDecimalDigitsSubset_containsExpectedCodePoints(
      final int validFromCodePoint,
      final int validToCodePoint) {

    final var subset = new cu().getDecimalDigitsSubset();

    assertThat(subset)
        .containsCodePoint(validFromCodePoint)
        .containsCodePoint(validToCodePoint)
        .containsCodePoint(validFromCodePoint + (validToCodePoint - validFromCodePoint) / 2);
  }

  @Test
  void getDecimalDigitsSubset_toString_returnsExpectedValue() {
    final var expected = "[0-9]";
    final var actual = new cu().getDecimalDigitsSubset().toString();
    assertThat(actual).isEqualTo(expected);
  }

  @Test
  void getDecimalDigitsSubset_toPattern_returnsExpectedValue() {
    final var expected = "[0-9]";
    final var actual = new cu().getDecimalDigitsSubset().toPattern();
    assertThat(actual).isEqualTo(expected);
    assertThatNoException().isThrownBy(() -> Pattern.compile(actual));
  }


}
