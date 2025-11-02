package com.bcpraha.prj.psafs.bl.core.customer;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.util.mail.BCiCommonMailService;
import com.bcpraha.common.util.mail.BCiMailDataCommand;

/**
 * <p>
 * Title: {@link BCiEmailSupportMailService}
 * </p>
 * <p>
 * Description: PSAFS mail service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 10. 4. 2014 16:59:27
 * @version $Rev$
 */
public interface BCiEmailSupportMailService<T extends BCiOutputDataObject> extends BCiCommonMailService<T> {

	/**
	 * Gets body that would be sent in the email
	 * 
	 * @param aMailDataCommand mail data command
	 * @return mail body
	 */
	String getMailBody(BCiMailDataCommand<T> aMailDataCommand);
}
