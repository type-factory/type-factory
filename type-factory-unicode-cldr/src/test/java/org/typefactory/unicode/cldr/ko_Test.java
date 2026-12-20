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
 * Unit tests for the Korean language 'ko' resource bundle as defined
 * by the Unicode Common Locale Data Repository (CLDR).
 */
@Generated(
    comments = """
        This file of unit tests for the Korean language 'ko' resource bundle is generated
        from the Unicode Common Locale Data Repository (CLDR) datasets.""",
    value = "org.typefactory:type-factory-unicode-cldr-code-generator")
class ko_Test extends root_Test {

  @Test
  void defaultConstructor_successfullyCreatesInstance() {

    final var instance = new ko();

    assertThat(instance)
        .isInstanceOf(ko.class)
        .isInstanceOf(root.class)
        .isInstanceOf(AbstractCldrResourceBundle.class)
        .isInstanceOf(ResourceBundle.class);

    assertThat(instance.resourceBundleName()).isEqualTo("org.typefactory.unicode.cldr_ko");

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
        .withMessage("Cannot load locale data for key 'nonexistent_key' from resource org.typefactory.unicode.cldr_ko");
  }

  @ParameterizedTest
  @MethodSource("org.typefactory.unicode.cldr.AbstractCldrResourceBundle_Test#constructorTestArguments")
  void constructor_successfullyCreatesInstanceWithParameters(
      final Subset standardSubset,
      final Subset auxiliarySubset,
      final Subset punctuationSubset,
      final Subset decimalDigitsSubset) {

    final var instance = new ko(standardSubset, auxiliarySubset, punctuationSubset, decimalDigitsSubset);

    assertThat(instance)
        .isInstanceOf(ko.class)
        .isInstanceOf(root.class)
        .isInstanceOf(AbstractCldrResourceBundle.class)
        .isInstanceOf(ResourceBundle.class);

    assertThat(instance.resourceBundleName()).isEqualTo("org.typefactory.unicode.cldr_ko");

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
        .withMessage("Cannot load locale data for key 'nonexistent_key' from resource org.typefactory.unicode.cldr_ko");

    if (standardSubset != null) assertThat(instance.getStandardSubset()).isSameAs(standardSubset);
    if (auxiliarySubset != null) assertThat(instance.getAuxiliarySubset()).isSameAs(auxiliarySubset);
    if (punctuationSubset != null) assertThat(instance.getPunctuationSubset()).isSameAs(punctuationSubset);
    if (decimalDigitsSubset != null) assertThat(instance.getDecimalDigitsSubset()).isSameAs(decimalDigitsSubset);
  }

  @ParameterizedTest
  @CsvSource(delimiter = '|', useHeadersInDisplayName = true, textBlock = """
      VALID_FROM | VALID_TO
      0x00ac00   | 0x00d7a3
      """)
  void getStandardSubset_containsExpectedCodePoints(
      final int validFromCodePoint,
      final int validToCodePoint) {

    final var subset = new ko().getStandardSubset();

    assertThat(subset)
        .containsCodePoint(validFromCodePoint)
        .containsCodePoint(validToCodePoint)
        .containsCodePoint(validFromCodePoint + (validToCodePoint - validFromCodePoint) / 2);
  }

  @Test
  void getStandardSubset_toString_returnsExpectedValue() {
    final var expected = "[가-힣]";
    final var actual = new ko().getStandardSubset().toString();
    assertThat(actual).isEqualTo(expected);
  }

  @Test
  void getStandardSubset_toPattern_returnsExpectedValue() {
    final var expected = "[가-힣]";
    final var actual = new ko().getStandardSubset().toPattern();
    assertThat(actual).isEqualTo(expected);
    assertThatNoException().isThrownBy(() -> Pattern.compile(actual));
  }

  @Test
  void getStandardSubet_matchesContentsOfUnicodeSet() {

    final var subset = new ko().getStandardSubset();

    final var icu4jLocale = com.ibm.icu.util.ULocale.forLanguageTag("ko");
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
      0x001100   | 0x001112
      0x001161   | 0x001175
      0x0011a8   | 0x0011c2
      0x004e18   | 0x004e18
      0x004e32   | 0x004e32
      0x004e43   | 0x004e43
      0x004e45   | 0x004e45
      0x004e56   | 0x004e56
      0x004e5d   | 0x004e5e
      0x004e6b   | 0x004e6b
      0x004e7e   | 0x004e7e
      0x004e82   | 0x004e82
      0x004e98   | 0x004e98
      0x004ea4   | 0x004ea4
      0x004eac   | 0x004eac
      0x004ec7   | 0x004ec7
      0x004eca   | 0x004ecb
      0x004ef6   | 0x004ef7
      0x004f01   | 0x004f01
      0x004f0b   | 0x004f0b
      0x004f0e   | 0x004f0e
      0x004f3d   | 0x004f3d
      0x004f73   | 0x004f73
      0x004f76   | 0x004f76
      0x004f83   | 0x004f83
      0x004f86   | 0x004f86
      0x004f8a   | 0x004f8a
      0x004f9b   | 0x004f9b
      0x004fc2   | 0x004fc2
      0x004fd3   | 0x004fd3
      0x004ff1   | 0x004ff1
      0x00500b   | 0x00500b
      0x00501e   | 0x00501e
      0x005026   | 0x005026
      0x005028   | 0x005028
      0x005047   | 0x005048
      0x005065   | 0x005065
      0x005080   | 0x005080
      0x005091   | 0x005091
      0x0050be   | 0x0050be
      0x0050c5   | 0x0050c5
      0x0050d1   | 0x0050d1
      0x0050f9   | 0x0050f9
      0x005106   | 0x005106
      0x005109   | 0x005109
      0x00513a   | 0x00513a
      0x005149   | 0x005149
      0x00514b   | 0x00514b
      0x005162   | 0x005162
      0x005167   | 0x005167
      0x00516c   | 0x00516c
      0x005171   | 0x005171
      0x005176   | 0x005177
      0x00517c   | 0x00517c
      0x005180   | 0x005180
      0x0051a0   | 0x0051a0
      0x0051f1   | 0x0051f1
      0x00520a   | 0x00520a
      0x00522e   | 0x00522e
      0x005238   | 0x005238
      0x00523b   | 0x00523b
      0x00524b   | 0x00524b
      0x00525b   | 0x00525b
      0x005287   | 0x005287
      0x00528d   | 0x00528d
      0x005292   | 0x005292
      0x00529f   | 0x0052a0
      0x0052a4   | 0x0052a4
      0x0052ab   | 0x0052ab
      0x0052c1   | 0x0052c1
      0x0052cd   | 0x0052cd
      0x0052d8   | 0x0052d8
      0x0052e4   | 0x0052e4
      0x0052f8   | 0x0052f8
      0x0052fb   | 0x0052fb
      0x0052fe   | 0x0052fe
      0x005321   | 0x005321
      0x005323   | 0x005323
      0x005340   | 0x005340
      0x005357   | 0x005357
      0x005366   | 0x005366
      0x005374   | 0x005375
      0x005377   | 0x005377
      0x00537f   | 0x00537f
      0x0053a5   | 0x0053a5
      0x0053bb   | 0x0053bb
      0x0053ca   | 0x0053ca
      0x0053e3   | 0x0053e3
      0x0053e5   | 0x0053e5
      0x0053e9   | 0x0053e9
      0x0053eb   | 0x0053eb
      0x0053ef   | 0x0053ef
      0x005404   | 0x005404
      0x005409   | 0x005409
      0x00541b   | 0x00541b
      0x00544a   | 0x00544a
      0x005471   | 0x005471
      0x005475   | 0x005475
      0x00548e   | 0x00548e
      0x0054ac   | 0x0054ac
      0x0054e5   | 0x0054e5
      0x0054ed   | 0x0054ed
      0x005553   | 0x005553
      0x005580   | 0x005580
      0x005587   | 0x005587
      0x00559d   | 0x00559d
      0x0055ab   | 0x0055ac
      0x0055dc   | 0x0055dc
      0x005609   | 0x005609
      0x005614   | 0x005614
      0x005668   | 0x005668
      0x0056ca   | 0x0056ca
      0x0056f0   | 0x0056f0
      0x0056fa   | 0x0056fa
      0x005708   | 0x005708
      0x00570b   | 0x00570b
      0x00572d   | 0x00572d
      0x00573b   | 0x00573b
      0x005747   | 0x005747
      0x00574e   | 0x00574e
      0x005751   | 0x005751
      0x005764   | 0x005764
      0x005770   | 0x005770
      0x005775   | 0x005775
      0x0057a2   | 0x0057a2
      0x0057fa   | 0x0057fa
      0x0057fc   | 0x0057fc
      0x005800   | 0x005800
      0x005805   | 0x005805
      0x005808   | 0x005808
      0x00582a   | 0x00582a
      0x00583a   | 0x00583a
      0x00584a   | 0x00584a
      0x00584f   | 0x00584f
      0x005883   | 0x005883
      0x0058be   | 0x0058be
      0x0058d9   | 0x0058d9
      0x0058de   | 0x0058de
      0x005914   | 0x005914
      0x005947   | 0x005948
      0x00594e   | 0x00594e
      0x005951   | 0x005951
      0x005978   | 0x005978
      0x005993   | 0x005993
      0x005997   | 0x005997
      0x0059d1   | 0x0059d1
      0x0059dc   | 0x0059dc
      0x0059e6   | 0x0059e6
      0x005a18   | 0x005a18
      0x005a1c   | 0x005a1c
      0x005ac1   | 0x005ac1
      0x005b0c   | 0x005b0c
      0x005b54   | 0x005b54
      0x005b63   | 0x005b64
      0x005b8f   | 0x005b8f
      0x005b98   | 0x005b98
      0x005ba2   | 0x005ba2
      0x005bae   | 0x005bae
      0x005bb6   | 0x005bb6
      0x005bc4   | 0x005bc4
      0x005bc7   | 0x005bc7
      0x005be1   | 0x005be1
      0x005bec   | 0x005bec
      0x005c3b   | 0x005c3b
      0x005c40   | 0x005c40
      0x005c45   | 0x005c46
      0x005c48   | 0x005c48
      0x005c90   | 0x005c90
      0x005ca1   | 0x005ca1
      0x005cac   | 0x005cac
      0x005d0e   | 0x005d0e
      0x005d11   | 0x005d11
      0x005d17   | 0x005d17
      0x005d4c   | 0x005d4c
      0x005d50   | 0x005d50
      0x005d87   | 0x005d87
      0x005da0   | 0x005da0
      0x005de5   | 0x005de5
      0x005de7   | 0x005de8
      0x005df1   | 0x005df1
      0x005dfe   | 0x005dfe
      0x005e72   | 0x005e72
      0x005e79   | 0x005e79
      0x005e7e   | 0x005e7e
      0x005e9a   | 0x005e9a
      0x005eab   | 0x005eab
      0x005eb7   | 0x005eb7
      0x005eca   | 0x005eca
      0x005ed0   | 0x005ed0
      0x005ed3   | 0x005ed3
      0x005ee3   | 0x005ee3
      0x005efa   | 0x005efa
      0x005f13   | 0x005f13
      0x005f3a   | 0x005f3a
      0x005f4a   | 0x005f4a
      0x005f91   | 0x005f91
      0x005fcc   | 0x005fcc
      0x006025   | 0x006025
      0x00602a   | 0x00602a
      0x00602f   | 0x00602f
      0x006050   | 0x006050
      0x00605d   | 0x00605d
      0x00606a   | 0x00606a
      0x00606d   | 0x00606d
      0x0060b8   | 0x0060b8
      0x006106   | 0x006106
      0x00611f   | 0x00611f
      0x006127   | 0x006127
      0x006137   | 0x006137
      0x00613e   | 0x00613e
      0x00614a   | 0x00614a
      0x006163   | 0x006164
      0x006168   | 0x006168
      0x006176   | 0x006177
      0x0061a9   | 0x0061a9
      0x0061ac   | 0x0061ac
      0x0061be   | 0x0061be
      0x0061c3   | 0x0061c3
      0x0061c7   | 0x0061c7
      0x0061e6   | 0x0061e6
      0x0061f6   | 0x0061f6
      0x0061fc   | 0x0061fc
      0x006208   | 0x006208
      0x006212   | 0x006212
      0x00621f   | 0x00621f
      0x006221   | 0x006221
      0x006271   | 0x006271
      0x006280   | 0x006280
      0x006289   | 0x006289
      0x0062c9   | 0x0062c9
      0x0062cf   | 0x0062d0
      0x0062d2   | 0x0062d2
      0x0062d8   | 0x0062d8
      0x0062ec   | 0x0062ec
      0x0062ee   | 0x0062ee
      0x0062f1   | 0x0062f1
      0x0062f3   | 0x0062f3
      0x0062f7   | 0x0062f7
      0x0062ff   | 0x0062ff
      0x00634f   | 0x00634f
      0x00636e   | 0x00636e
      0x006372   | 0x006372
      0x00637a   | 0x00637a
      0x006398   | 0x006398
      0x00639b   | 0x00639b
      0x0063a7   | 0x0063a7
      0x0063c0   | 0x0063c0
      0x0063c6   | 0x0063c6
      0x0063ed   | 0x0063ed
      0x0064ca   | 0x0064ca
      0x0064ce   | 0x0064ce
      0x0064d2   | 0x0064d2
      0x0064da   | 0x0064da
      0x0064e7   | 0x0064e7
      0x00652a   | 0x00652a
      0x006537   | 0x006537
      0x006539   | 0x006539
      0x00653b   | 0x00653b
      0x006545   | 0x006545
      0x00654e   | 0x00654e
      0x006551   | 0x006551
      0x006562   | 0x006562
      0x00656c   | 0x00656c
      0x006572   | 0x006572
      0x00659b   | 0x00659b
      0x0065a4   | 0x0065a4
      0x0065d7   | 0x0065d7
      0x0065e3   | 0x0065e3
      0x006606   | 0x006606
      0x006611   | 0x006611
      0x00666f   | 0x00666f
      0x006677   | 0x006677
      0x006687   | 0x006687
      0x006696   | 0x006696
      0x0066a0   | 0x0066a0
      0x0066bb   | 0x0066bb
      0x0066e0   | 0x0066e0
      0x0066f2   | 0x0066f2
      0x0066f4   | 0x0066f4
      0x0066f7   | 0x0066f7
      0x006717   | 0x006717
      0x00671e   | 0x00671f
      0x00673a   | 0x00673a
      0x006746   | 0x006746
      0x00675e   | 0x00675e
      0x006770   | 0x006770
      0x00678f   | 0x00678f
      0x00679c   | 0x00679c
      0x0067af   | 0x0067af
      0x0067b6   | 0x0067b6
      0x0067b8   | 0x0067b8
      0x0067d1   | 0x0067d1
      0x0067e9   | 0x0067e9
      0x0067ec   | 0x0067ec
      0x0067ef   | 0x0067ef
      0x006821   | 0x006821
      0x006839   | 0x006839
      0x00683c   | 0x00683c
      0x006840   | 0x006840
      0x006842   | 0x006842
      0x006854   | 0x006854
      0x00687f   | 0x00687f
      0x00688f   | 0x00688f
      0x006897   | 0x006897
      0x0068b0   | 0x0068b1
      0x0068c4   | 0x0068c4
      0x0068cb   | 0x0068cb
      0x0068cd   | 0x0068cd
      0x0068d8   | 0x0068d8
      0x0068e8   | 0x0068e8
      0x0068fa   | 0x0068fa
      0x006957   | 0x006957
      0x006960   | 0x006960
      0x006975   | 0x006975
      0x0069c1   | 0x0069c1
      0x0069cb   | 0x0069cb
      0x0069d0   | 0x0069d0
      0x0069e8   | 0x0069e8
      0x0069ea   | 0x0069ea
      0x0069fb   | 0x0069fb
      0x0069ff   | 0x0069ff
      0x006a02   | 0x006a02
      0x006a44   | 0x006a44
      0x006a4b   | 0x006a4b
      0x006a58   | 0x006a58
      0x006a5f   | 0x006a5f
      0x006a84   | 0x006a84
      0x006a8e   | 0x006a8e
      0x006aa2   | 0x006aa2
      0x006ac3   | 0x006ac3
      0x006b04   | 0x006b04
      0x006b0a   | 0x006b0a
      0x006b3a   | 0x006b3a
      0x006b3e   | 0x006b3e
      0x006b4c   | 0x006b4c
      0x006b50   | 0x006b50
      0x006b78   | 0x006b78
      0x006bbc   | 0x006bbc
      0x006bc6   | 0x006bc6
      0x006bec   | 0x006bec
      0x006c23   | 0x006c23
      0x006c42   | 0x006c42
      0x006c5f   | 0x006c5f
      0x006c68   | 0x006c68
      0x006c72   | 0x006c72
      0x006c7a   | 0x006c7a
      0x006c7d   | 0x006c7d
      0x006c82   | 0x006c82
      0x006cbd   | 0x006cbd
      0x006d1b   | 0x006d1b
      0x006d38   | 0x006d38
      0x006d6a   | 0x006d6a
      0x006d87   | 0x006d87
      0x006dc3   | 0x006dc3
      0x006dc7   | 0x006dc7
      0x006e1b   | 0x006e1b
      0x006e20   | 0x006e20
      0x006e34   | 0x006e34
      0x006e73   | 0x006e73
      0x006e9d   | 0x006e9d
      0x006eaa   | 0x006eaa
      0x006ed1   | 0x006ed1
      0x006efe   | 0x006efe
      0x006f11   | 0x006f11
      0x006f54   | 0x006f54
      0x006f70   | 0x006f70
      0x006f97   | 0x006f97
      0x006fc0   | 0x006fc0
      0x006feb   | 0x006feb
      0x00704c   | 0x00704c
      0x007078   | 0x007078
      0x007085   | 0x007085
      0x00709a   | 0x00709a
      0x0070ac   | 0x0070ac
      0x0070d9   | 0x0070d9
      0x0070f1   | 0x0070f1
      0x007156   | 0x007156
      0x00721b   | 0x00721b
      0x00727d   | 0x00727d
      0x0072ac   | 0x0072ac
      0x0072c2   | 0x0072c2
      0x0072d7   | 0x0072d7
      0x0072e1   | 0x0072e1
      0x0072fc   | 0x0072fc
      0x007357   | 0x007357
      0x007396   | 0x007396
      0x007398   | 0x007398
      0x0073c2   | 0x0073c2
      0x0073cf   | 0x0073cf
      0x0073d6   | 0x0073d6
      0x0073d9   | 0x0073d9
      0x0073de   | 0x0073de
      0x0073ea   | 0x0073ea
      0x007403   | 0x007403
      0x007426   | 0x007426
      0x007428   | 0x007428
      0x00742a   | 0x00742a
      0x00742f   | 0x00742f
      0x007434   | 0x007434
      0x00747e   | 0x00747e
      0x007482   | 0x007482
      0x00749f   | 0x00749f
      0x0074a3   | 0x0074a3
      0x0074a5   | 0x0074a5
      0x0074ca   | 0x0074ca
      0x0074d8   | 0x0074d8
      0x0074dc   | 0x0074dc
      0x007504   | 0x007504
      0x007518   | 0x007518
      0x007532   | 0x007532
      0x007537   | 0x007537
      0x007547   | 0x007547
      0x00754c   | 0x00754c
      0x007578   | 0x007578
      0x00757a   | 0x00757a
      0x00757f   | 0x00757f
      0x007586   | 0x007586
      0x0075a5   | 0x0075a5
      0x0075b3   | 0x0075b3
      0x0075c2   | 0x0075c2
      0x0075d9   | 0x0075d9
      0x0075fc   | 0x0075fc
      0x00764e   | 0x00764e
      0x007669   | 0x007669
      0x007678   | 0x007678
      0x007686   | 0x007686
      0x00768e   | 0x00768e
      0x007690   | 0x007690
      0x0076d6   | 0x0076d6
      0x0076e3   | 0x0076e3
      0x00770b   | 0x00770b
      0x007737   | 0x007737
      0x00777e   | 0x00777e
      0x0077b0   | 0x0077b0
      0x0077bc   | 0x0077bc
      0x0077bf   | 0x0077bf
      0x0077dc   | 0x0077dc
      0x0077e9   | 0x0077e9
      0x0077ef   | 0x0077ef
      0x007845   | 0x007845
      0x00786c   | 0x00786c
      0x007881   | 0x007881
      0x0078a3   | 0x0078a3
      0x0078ce   | 0x0078ce
      0x0078ec   | 0x0078ec
      0x0078ef   | 0x0078ef
      0x0078f5   | 0x0078f5
      0x007941   | 0x007941
      0x007947   | 0x007948
      0x00795b   | 0x00795b
      0x00797a   | 0x00797a
      0x007981   | 0x007981
      0x0079bd   | 0x0079bd
      0x0079d1   | 0x0079d1
      0x007a08   | 0x007a08
      0x007a3c   | 0x007a3d
      0x007a3f   | 0x007a40
      0x007a76   | 0x007a76
      0x007a79   | 0x007a7a
      0x007a98   | 0x007a98
      0x007a9f   | 0x007a9f
      0x007aae   | 0x007aae
      0x007aba   | 0x007aba
      0x007ac5   | 0x007ac5
      0x007adf   | 0x007adf
      0x007aed   | 0x007aed
      0x007af6   | 0x007af6
      0x007aff   | 0x007aff
      0x007b4b   | 0x007b4b
      0x007b50   | 0x007b50
      0x007b60   | 0x007b60
      0x007b87   | 0x007b87
      0x007b95   | 0x007b95
      0x007b9d   | 0x007b9d
      0x007ba1   | 0x007ba1
      0x007c21   | 0x007c21
      0x007cb3   | 0x007cb3
      0x007ce0   | 0x007ce0
      0x007cfb   | 0x007cfb
      0x007cfe   | 0x007cfe
      0x007d00   | 0x007d00
      0x007d0d   | 0x007d0d
      0x007d18   | 0x007d18
      0x007d1a   | 0x007d1a
      0x007d3a   | 0x007d3a
      0x007d45   | 0x007d45
      0x007d50   | 0x007d50
      0x007d5e   | 0x007d5e
      0x007d66   | 0x007d66
      0x007d73   | 0x007d73
      0x007d79   | 0x007d79
      0x007d7f   | 0x007d7f
      0x007d93   | 0x007d93
      0x007db1   | 0x007db1
      0x007dba   | 0x007dba
      0x007dca   | 0x007dca
      0x007e6b   | 0x007e6b
      0x007e6d   | 0x007e6d
      0x007e7c   | 0x007e7c
      0x007f3a   | 0x007f3a
      0x007f50   | 0x007f50
      0x007f6b   | 0x007f6b
      0x007f85   | 0x007f85
      0x007f88   | 0x007f88
      0x007f8c   | 0x007f8c
      0x007f94   | 0x007f94
      0x007fa4   | 0x007fa4
      0x007fb9   | 0x007fb9
      0x007ff9   | 0x007ff9
      0x008003   | 0x008003
      0x008006   | 0x008006
      0x008009   | 0x008009
      0x008015   | 0x008015
      0x00802d   | 0x00802d
      0x00803f   | 0x00803f
      0x00808c   | 0x00808c
      0x00809d   | 0x00809d
      0x0080a1   | 0x0080a1
      0x0080a9   | 0x0080a9
      0x0080af   | 0x0080af
      0x0080b1   | 0x0080b1
      0x0080db   | 0x0080db
      0x0080f1   | 0x0080f1
      0x00811a   | 0x00811b
      0x008154   | 0x008154
      0x008171   | 0x008171
      0x008188   | 0x008188
      0x00818f   | 0x00818f
      0x0081a0   | 0x0081a0
      0x0081d8   | 0x0081d8
      0x0081fc   | 0x0081fc
      0x008205   | 0x008205
      0x00820a   | 0x00820a
      0x008221   | 0x008221
      0x00826e   | 0x00826e
      0x008271   | 0x008271
      0x00828e   | 0x00828e
      0x0082a5   | 0x0082a5
      0x0082a9   | 0x0082a9
      0x0082b9   | 0x0082b9
      0x0082db   | 0x0082db
      0x0082df   | 0x0082df
      0x0082e6   | 0x0082e6
      0x0082fd   | 0x0082fd
      0x008304   | 0x008304
      0x008396   | 0x008396
      0x0083c5   | 0x0083c5
      0x0083ca   | 0x0083ca
      0x0083cc   | 0x0083cc
      0x0083d3   | 0x0083d3
      0x0083eb   | 0x0083eb
      0x0083f0   | 0x0083f0
      0x00843d   | 0x00843d
      0x00845b   | 0x00845b
      0x008475   | 0x008475
      0x0084cb   | 0x0084cb
      0x00854e   | 0x00854e
      0x008568   | 0x008568
      0x008591   | 0x008591
      0x0085c1   | 0x0085c1
      0x0085cd   | 0x0085cd
      0x0085ff   | 0x0085ff
      0x00862d   | 0x00862d
      0x00863f   | 0x00863f
      0x008654   | 0x008654
      0x0086a3   | 0x0086a3
      0x0086df   | 0x0086df
      0x00874e   | 0x00874e
      0x0087ba   | 0x0087ba
      0x00881f   | 0x00881f
      0x008831   | 0x008831
      0x008857   | 0x008857
      0x008862   | 0x008862
      0x008872   | 0x008872
      0x00887e   | 0x00887f
      0x008888   | 0x008888
      0x00889e   | 0x00889e
      0x0088b4   | 0x0088b4
      0x0088d9   | 0x0088d9
      0x0088f8   | 0x0088f8
      0x008910   | 0x008910
      0x008941   | 0x008941
      0x00895f   | 0x00895f
      0x008964   | 0x008964
      0x00898b   | 0x00898b
      0x00898f   | 0x00898f
      0x0089a1   | 0x0089a1
      0x0089b2   | 0x0089b2
      0x0089ba   | 0x0089ba
      0x0089c0   | 0x0089c0
      0x0089d2   | 0x0089d2
      0x008a08   | 0x008a08
      0x008a18   | 0x008a18
      0x008a23   | 0x008a23
      0x008a36   | 0x008a36
      0x008a6d   | 0x008a6d
      0x008a87   | 0x008a87
      0x008aa1   | 0x008aa1
      0x008aa5   | 0x008aa5
      0x008ab2   | 0x008ab2
      0x008aeb   | 0x008aeb
      0x008afe   | 0x008afe
      0x008b19   | 0x008b19
      0x008b1b   | 0x008b1b
      0x008b33   | 0x008b33
      0x008b39   | 0x008b39
      0x008b4f   | 0x008b4f
      0x008b66   | 0x008b66
      0x008b74   | 0x008b74
      0x008c37   | 0x008c37
      0x008c3f   | 0x008c3f
      0x008c48   | 0x008c48
      0x008ca2   | 0x008ca2
      0x008cab   | 0x008cab
      0x008cb4   | 0x008cb4
      0x008cc8   | 0x008cc8
      0x008cfc   | 0x008cfc
      0x008d73   | 0x008d73
      0x008d77   | 0x008d77
      0x008dcf   | 0x008dcf
      0x008ddd   | 0x008ddd
      0x008de8   | 0x008de8
      0x008e1e   | 0x008e1e
      0x008e47   | 0x008e47
      0x008e76   | 0x008e76
      0x008eac   | 0x008eac
      0x008ec0   | 0x008ec0
      0x008eca   | 0x008eca
      0x008ecc   | 0x008ecd
      0x008efb   | 0x008efb
      0x008f03   | 0x008f03
      0x008f15   | 0x008f15
      0x008f4e   | 0x008f4e
      0x008f5f   | 0x008f5f
      0x008f9c   | 0x008f9c
      0x008fd1   | 0x008fd1
      0x008fe6   | 0x008fe6
      0x008ff2   | 0x008ff2
      0x009002   | 0x009002
      0x009011   | 0x009011
      0x009015   | 0x009015
      0x009035   | 0x009035
      0x00904e   | 0x00904e
      0x009063   | 0x009063
      0x00907d   | 0x00907d
      0x00908f   | 0x00908f
      0x0090a3   | 0x0090a3
      0x0090af   | 0x0090af
      0x0090b1   | 0x0090b1
      0x0090ca   | 0x0090ca
      0x0090ce   | 0x0090ce
      0x0090e1   | 0x0090e1
      0x0090ed   | 0x0090ed
      0x00916a   | 0x00916a
      0x0091b5   | 0x0091b5
      0x0091d1   | 0x0091d1
      0x009210   | 0x009210
      0x00921e   | 0x00921e
      0x009240   | 0x009240
      0x009245   | 0x009245
      0x009257   | 0x009257
      0x009264   | 0x009264
      0x0092b6   | 0x0092b6
      0x0092f8   | 0x0092f8
      0x0092fc   | 0x0092fc
      0x009321   | 0x009321
      0x009324   | 0x009324
      0x009326   | 0x009326
      0x00932e   | 0x00932e
      0x00934b   | 0x00934b
      0x009375   | 0x009375
      0x00938c   | 0x00938c
      0x0093a7   | 0x0093a7
      0x0093e1   | 0x0093e1
      0x009451   | 0x009452
      0x00945b   | 0x00945b
      0x00958b   | 0x00958b
      0x009593   | 0x009593
      0x009598   | 0x009598
      0x0095a3   | 0x0095a3
      0x0095a8   | 0x0095a8
      0x0095d5   | 0x0095d5
      0x0095dc   | 0x0095dc
      0x00964d   | 0x00964d
      0x00968e   | 0x00968e
      0x009694   | 0x009694
      0x009699   | 0x009699
      0x0096c7   | 0x0096c7
      0x0096e3   | 0x0096e3
      0x00978f   | 0x00978f
      0x0097a0   | 0x0097a0
      0x0097a8   | 0x0097a8
      0x0097ab   | 0x0097ab
      0x009803   | 0x009803
      0x009838   | 0x009838
      0x009846   | 0x009846
      0x009867   | 0x009867
      0x0098e2   | 0x0098e2
      0x009903   | 0x009903
      0x009928   | 0x009928
      0x009949   | 0x009949
      0x00994b   | 0x00994b
      0x009951   | 0x009951
      0x0099d2   | 0x0099d2
      0x0099d5   | 0x0099d5
      0x0099f1   | 0x0099f1
      0x009a0e   | 0x009a0f
      0x009a2b   | 0x009a2b
      0x009a45   | 0x009a45
      0x009a55   | 0x009a55
      0x009a5a   | 0x009a5a
      0x009a65   | 0x009a65
      0x009aa8   | 0x009aa8
      0x009ad8   | 0x009ad8
      0x009b3c   | 0x009b3c
      0x009b41   | 0x009b41
      0x009bab   | 0x009bab
      0x009be4   | 0x009be4
      0x009be8   | 0x009be8
      0x009c47   | 0x009c47
      0x009ce9   | 0x009ce9
      0x009d51   | 0x009d51
      0x009d60   | 0x009d60
      0x009dc4   | 0x009dc4
      0x009dd7   | 0x009dd7
      0x009e1e   | 0x009e1e
      0x009e92   | 0x009e92
      0x009eb4   | 0x009eb4
      0x009ed4   | 0x009ed4
      0x009f13   | 0x009f13
      0x009f95   | 0x009f95
      0x009f9c   | 0x009f9c
      """)
  void getAuxiliarySubset_containsExpectedCodePoints(
      final int validFromCodePoint,
      final int validToCodePoint) {

    final var subset = new ko().getAuxiliarySubset();

    assertThat(subset)
        .containsCodePoint(validFromCodePoint)
        .containsCodePoint(validToCodePoint)
        .containsCodePoint(validFromCodePoint + (validToCodePoint - validFromCodePoint) / 2);
  }

  @Test
  void getAuxiliarySubset_toString_returnsExpectedValue() {
    final var expected = "[ᄀ-하-ᅵᆨ-ᇂ丘串乃久乖九乞乫乾亂亘交京仇今介件价企伋伎伽佳佶侃來侊供係俓俱個倞倦倨假偈健傀傑傾僅僑價儆儉儺光克兢內公共其具兼冀冠凱刊刮券刻剋剛劇劍劒功加劤劫勁勍勘勤勸勻勾匡匣區南卦却卵卷卿厥去及口句叩叫可各吉君告呱呵咎咬哥哭啓喀喇喝喫喬嗜嘉嘔器囊困固圈國圭圻均坎坑坤坰坵垢基埼堀堅堈堪堺塊塏境墾壙壞夔奇奈奎契奸妓妗姑姜姦娘娜嫁嬌孔季孤宏官客宮家寄寇寡寬尻局居屆屈岐岡岬崎崑崗嵌嵐嶇嶠工巧巨己巾干幹幾庚庫康廊廐廓廣建弓强彊徑忌急怪怯恐恝恪恭悸愆感愧愷愾慊慣慤慨慶慷憩憬憾懃懇懦懶懼戈戒戟戡扱技抉拉拏拐拒拘括拮拱拳拷拿捏据捲捺掘掛控揀揆揭擊擎擒據擧攪攷改攻故敎救敢敬敲斛斤旗旣昆昑景晷暇暖暠暻曠曲更曷朗朞期机杆杞杰枏果枯架枸柑柩柬柯校根格桀桂桔桿梏梗械梱棄棋棍棘棨棺楗楠極槁構槐槨槪槻槿樂橄橋橘機檄檎檢櫃欄權欺款歌歐歸殼毆毬氣求江汨汲決汽沂沽洛洸浪涇淃淇減渠渴湳溝溪滑滾漑潔潰澗激濫灌灸炅炚炬烙烱煖爛牽犬狂狗狡狼獗玖玘珂珏珖珙珞珪球琦琨琪琯琴瑾璂璟璣璥瓊瓘瓜甄甘甲男畇界畸畺畿疆疥疳痂痙痼癎癩癸皆皎皐盖監看眷睾瞰瞼瞿矜矩矯硅硬碁碣磎磬磯磵祁祇祈祛祺禁禽科稈稼稽稿穀究穹空窘窟窮窺竅竟竭競竿筋筐筠箇箕箝管簡粳糠系糾紀納紘級紺絅結絞給絳絹絿經綱綺緊繫繭繼缺罐罫羅羈羌羔群羹翹考耆耉耕耭耿肌肝股肩肯肱胛胱脚脛腔腱膈膏膠臘臼舅舊舡艮艱芎芥芩芹苛苟苦苽茄莖菅菊菌菓菫菰落葛葵蓋蕎蕨薑藁藍藿蘭蘿虔蚣蛟蝎螺蠟蠱街衢衲衾衿袈袞袴裙裸褐襁襟襤見規覡覲覺觀角計記訣訶詭誇誡誥課諫諾謙講謳謹譏警譴谷谿豈貢貫貴賈購赳起跏距跨踞蹇蹶躬軀車軌軍軻較輕轎轟辜近迦迲适逑逕逵過遣遽邏那邯邱郊郎郡郭酪醵金鈐鈞鉀鉅鉗鉤銶鋸鋼錡錤錦錮鍋鍵鎌鎧鏡鑑鑒鑛開間閘閣閨闕關降階隔隙雇難鞏鞠鞨鞫頃頸顆顧飢餃館饉饋饑駒駕駱騎騏騫驅驕驚驥骨高鬼魁鮫鯤鯨鱇鳩鵑鵠鷄鷗鸞麒麴黔鼓龕龜]";
    final var actual = new ko().getAuxiliarySubset().toString();
    assertThat(actual).isEqualTo(expected);
  }

  @Test
  void getAuxiliarySubset_toPattern_returnsExpectedValue() {
    final var expected = "[ᄀ-하-ᅵᆨ-ᇂ丘串乃久乖九乞乫乾亂亘交京仇今介件价企伋伎伽佳佶侃來侊供係俓俱個倞倦倨假偈健傀傑傾僅僑價儆儉儺光克兢內公共其具兼冀冠凱刊刮券刻剋剛劇劍劒功加劤劫勁勍勘勤勸勻勾匡匣區南卦却卵卷卿厥去及口句叩叫可各吉君告呱呵咎咬哥哭啓喀喇喝喫喬嗜嘉嘔器囊困固圈國圭圻均坎坑坤坰坵垢基埼堀堅堈堪堺塊塏境墾壙壞夔奇奈奎契奸妓妗姑姜姦娘娜嫁嬌孔季孤宏官客宮家寄寇寡寬尻局居屆屈岐岡岬崎崑崗嵌嵐嶇嶠工巧巨己巾干幹幾庚庫康廊廐廓廣建弓强彊徑忌急怪怯恐恝恪恭悸愆感愧愷愾慊慣慤慨慶慷憩憬憾懃懇懦懶懼戈戒戟戡扱技抉拉拏拐拒拘括拮拱拳拷拿捏据捲捺掘掛控揀揆揭擊擎擒據擧攪攷改攻故敎救敢敬敲斛斤旗旣昆昑景晷暇暖暠暻曠曲更曷朗朞期机杆杞杰枏果枯架枸柑柩柬柯校根格桀桂桔桿梏梗械梱棄棋棍棘棨棺楗楠極槁構槐槨槪槻槿樂橄橋橘機檄檎檢櫃欄權欺款歌歐歸殼毆毬氣求江汨汲決汽沂沽洛洸浪涇淃淇減渠渴湳溝溪滑滾漑潔潰澗激濫灌灸炅炚炬烙烱煖爛牽犬狂狗狡狼獗玖玘珂珏珖珙珞珪球琦琨琪琯琴瑾璂璟璣璥瓊瓘瓜甄甘甲男畇界畸畺畿疆疥疳痂痙痼癎癩癸皆皎皐盖監看眷睾瞰瞼瞿矜矩矯硅硬碁碣磎磬磯磵祁祇祈祛祺禁禽科稈稼稽稿穀究穹空窘窟窮窺竅竟竭競竿筋筐筠箇箕箝管簡粳糠系糾紀納紘級紺絅結絞給絳絹絿經綱綺緊繫繭繼缺罐罫羅羈羌羔群羹翹考耆耉耕耭耿肌肝股肩肯肱胛胱脚脛腔腱膈膏膠臘臼舅舊舡艮艱芎芥芩芹苛苟苦苽茄莖菅菊菌菓菫菰落葛葵蓋蕎蕨薑藁藍藿蘭蘿虔蚣蛟蝎螺蠟蠱街衢衲衾衿袈袞袴裙裸褐襁襟襤見規覡覲覺觀角計記訣訶詭誇誡誥課諫諾謙講謳謹譏警譴谷谿豈貢貫貴賈購赳起跏距跨踞蹇蹶躬軀車軌軍軻較輕轎轟辜近迦迲适逑逕逵過遣遽邏那邯邱郊郎郡郭酪醵金鈐鈞鉀鉅鉗鉤銶鋸鋼錡錤錦錮鍋鍵鎌鎧鏡鑑鑒鑛開間閘閣閨闕關降階隔隙雇難鞏鞠鞨鞫頃頸顆顧飢餃館饉饋饑駒駕駱騎騏騫驅驕驚驥骨高鬼魁鮫鯤鯨鱇鳩鵑鵠鷄鷗鸞麒麴黔鼓龕龜]";
    final var actual = new ko().getAuxiliarySubset().toPattern();
    assertThat(actual).isEqualTo(expected);
    assertThatNoException().isThrownBy(() -> Pattern.compile(actual));
  }


  @ParameterizedTest
  @CsvSource(delimiter = '|', useHeadersInDisplayName = true, textBlock = """
      VALID_FROM | VALID_TO
      0x000021   | 0x000023
      0x000025   | 0x000026
      0x000028   | 0x00002a
      0x00002c   | 0x00002f
      0x00003a   | 0x00003b
      0x00003f   | 0x000040
      0x00005b   | 0x00005d
      0x00005f   | 0x00005f
      0x00007b   | 0x00007b
      0x00007d   | 0x00007d
      0x0000a1   | 0x0000a1
      0x0000a7   | 0x0000a7
      0x0000b6   | 0x0000b7
      0x0000bf   | 0x0000bf
      0x002010   | 0x002011
      0x002014   | 0x002015
      0x002018   | 0x002019
      0x00201c   | 0x00201d
      0x002020   | 0x002021
      0x002025   | 0x002026
      0x002030   | 0x002030
      0x002032   | 0x002033
      0x00203b   | 0x00203b
      0x00203e   | 0x00203e
      0x003001   | 0x003003
      0x003008   | 0x003011
      0x003014   | 0x003015
      0x00301c   | 0x00301c
      0x0030fb   | 0x0030fb
      0x00ff01   | 0x00ff03
      0x00ff05   | 0x00ff0a
      0x00ff0c   | 0x00ff0f
      0x00ff1a   | 0x00ff1b
      0x00ff1f   | 0x00ff20
      0x00ff3b   | 0x00ff3d
      0x00ff3f   | 0x00ff3f
      0x00ff5b   | 0x00ff5b
      0x00ff5d   | 0x00ff5d
      """)
  void getPunctuationSubset_containsExpectedCodePoints(
      final int validFromCodePoint,
      final int validToCodePoint) {

    final var subset = new ko().getPunctuationSubset();

    assertThat(subset)
        .containsCodePoint(validFromCodePoint)
        .containsCodePoint(validToCodePoint)
        .containsCodePoint(validFromCodePoint + (validToCodePoint - validFromCodePoint) / 2);
  }

  @Test
  void getPunctuationSubset_toString_returnsExpectedValue() {
    final var expected = "[!-#%&(-*,-/:;?@[-]_{}¡§¶·¿‐‑—―‘’“”†‡‥…‰′″※‾、-〃〈-】〔〕〜・！-＃％-＊，-／：；？＠［-］＿｛｝]";
    final var actual = new ko().getPunctuationSubset().toString();
    assertThat(actual).isEqualTo(expected);
  }

  @Test
  void getPunctuationSubset_toPattern_returnsExpectedValue() {
    final var expected = "[!-#%&\\(-\\*,-/:;\\?@\\[-\\]_\\{\\}¡§¶·¿‐‑—―‘’“”†‡‥…‰′″※‾、-〃〈-】〔〕〜・！-＃％-＊，-／：；？＠［-］＿｛｝]";
    final var actual = new ko().getPunctuationSubset().toPattern();
    assertThat(actual).isEqualTo(expected);
    assertThatNoException().isThrownBy(() -> Pattern.compile(actual));
  }


}
