package com.bcpraha.prj.hdsm.bl.facade.datenverarbeitung;

import org.springframework.validation.annotation.Validated;

/**
 * <p>
 * Title: {@link BCiBenachrichtigungEmailService}
 * </p>
 * <p>
 * Description: BCiBenachrichtigungEmailFacade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 18.08.2020 12:05
 */
@Validated
public interface BCiBenachrichtigungEmailService {
	void executeJob();
}
