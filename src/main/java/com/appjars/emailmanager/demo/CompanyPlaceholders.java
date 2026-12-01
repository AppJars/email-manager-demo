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
package com.appjars.emailmanager.demo;

import com.appjars.emailmanager.model.PlaceholderDefinition;
import com.appjars.emailmanager.service.PlaceholderCatalog;
import java.util.List;
import org.springframework.stereotype.Component;

/**
 * Offers the application's own placeholder names in every template editor's palette, so a template
 * can use them without declaring them. The values are still supplied when the template is applied.
 */
@Component
public class CompanyPlaceholders implements PlaceholderCatalog {

  @Override
  public String getGroupName() {
    return "Company";
  }

  @Override
  public List<PlaceholderDefinition> getPlaceholders() {
    return List.of(
        new PlaceholderDefinition("companyName", "Company name", "AppJars Demo Store"),
        new PlaceholderDefinition("supportEmail", "Support e-mail", "support@example.com"));
  }
}
