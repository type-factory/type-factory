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
package org.typefactory.impl;

interface Converter {

  /**
   * Indicates whether there are any configured conversions.
   *
   * @return {@code true} if there are no conversions configured, {@code false} otherwise.
   */
  boolean isEmpty();

  /**
   * The maximum number of code-points that a single code-point could be converted to.
   */
  int getMaxConvertedLength();

  /**
   * Creates a reusable {@link ConverterResults} instance that should be used with the
   * {@link #convertCodePointIfRequired(int, int, ConverterResults)} method.
   *
   * @return a reusable {@link ConverterResults} instance.
   */
  ConverterResults createConverterResults();

  /**
   * Converts the current code-point when a conversion is configured, storing the result in {@code converterResults}.
   * A {@code null} converted sequence indicates that no conversion was required.
   */
  void convertCodePointIfRequired(final int currentCodePoint, final int currentIndex, final ConverterResults converterResults);

  static ConverterBuilder builder() {
    return new ConverterBuilder();
  }

  interface ConverterResults {

    int getConvertFromIndex();

    /**
     * @return the converted code-point sequence, or {@code null} if no conversion was required.
     */
    int[] getConvertToCodePointSequence();
  }

}
