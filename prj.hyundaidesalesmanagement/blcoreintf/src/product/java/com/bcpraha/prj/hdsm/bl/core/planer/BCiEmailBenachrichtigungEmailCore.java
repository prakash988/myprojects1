package com.bcpraha.prj.hdsm.bl.core.planer;

import com.bcpraha.prj.hdsm.common.to.haendler.BCiBenachrichtigungEmailOTO;

/**
 * <p>
 * Title: {@link BCiEmailBenachrichtigungEmailCore}
 * </p>
 * <p>
 * Description: Core interface for sending EmailBenachrichtigung emails according to the parameters.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ladislav.nagy
 * @date 14.08.2020 19:38
 */
public interface BCiEmailBenachrichtigungEmailCore {

	void sendEmails (BCiBenachrichtigungEmailOTO aEmailData) throws Exception /*or alternatively use throws BCxBadEmailConfigurationException, BCxEmailTransferException*/;

}
