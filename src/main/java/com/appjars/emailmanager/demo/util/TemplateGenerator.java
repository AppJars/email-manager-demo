/*-
 * #%L
 * Email Manager AppJars - Demo
 * %%
 * Copyright (C) 2023 - 2026 Flowing Code
 * %%
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 * #L%
 */
package com.appjars.emailmanager.demo.util;

import com.appjars.emailmanager.model.TemplateDto;
import com.appjars.emailmanager.model.TemplatePlaceholderDto;
import java.util.List;

/**
 * Builds the sample templates that populate the template list on first run.
 *
 * <p>The set covers a plain-text and an HTML template, required and optional placeholders, names
 * offered by the demo's own {@code CompanyPlaceholders} catalogue, and an inactive template that is
 * listed but not offered when composing.
 */
public class TemplateGenerator {

  private TemplateGenerator() {}

  /** Returns the sample templates, each valid for {@code TemplateService.save}. */
  public static List<TemplateDto> sampleTemplates() {
    return List.of(
        template(
            "Order shipped",
            "Tells a customer their order is on its way",
            "Your order {{orderNumber}} has shipped",
            "Dear {{customerName}},\n\n"
                + "Good news! Your order {{orderNumber}} is on its way with {{carrier}} and should "
                + "arrive within 3 business days.\n\n"
                + "The {{companyName}} team",
            false,
            true,
            placeholder("customerName", "Customer name", "Ada Lovelace", true, 0),
            placeholder("orderNumber", "Order number", "10432", true, 1),
            placeholder("carrier", "Carrier", "DHL Express", false, 2)),
        template(
            "Welcome",
            "Greets a new customer once their account is ready",
            "Welcome to {{companyName}}, {{customerName}}",
            "<h2>Welcome aboard, {{customerName}}!</h2>"
                + "<p>Your <b>{{companyName}}</b> account is ready. Sign in with "
                + "<b>{{loginEmail}}</b> to get started.</p>"
                + "<p>Questions? Write to us at {{supportEmail}}.</p>",
            true,
            true,
            placeholder("customerName", "Customer name", "Ada Lovelace", true, 0),
            placeholder("loginEmail", "Sign-in e-mail", "ada@example.com", false, 1)),
        template(
            "Spring sale",
            "Seasonal promotion, switched off until the next campaign",
            "{{discount}} off everything this week",
            "<h2>Spring sale: {{discount}} off</h2>"
                + "<p>Everything in the {{companyName}} store is <b>{{discount}} off</b> until "
                + "Sunday.</p>",
            true,
            false,
            placeholder("discount", "Discount", "20%", true, 0)));
  }

  private static TemplateDto template(String name, String description, String subject,
      String body, boolean html, boolean active, TemplatePlaceholderDto... placeholders) {
    return TemplateDto.builder()
        .name(name)
        .description(description)
        .subject(subject)
        .body(body)
        .html(html)
        .active(active)
        .placeholders(List.of(placeholders))
        .build();
  }

  private static TemplatePlaceholderDto placeholder(
      String name, String label, String sampleValue, boolean required, int displayOrder) {
    return TemplatePlaceholderDto.builder()
        .name(name)
        .label(label)
        .sampleValue(sampleValue)
        .required(required)
        .displayOrder(displayOrder)
        .build();
  }
}
