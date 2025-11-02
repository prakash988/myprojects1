package com.bcpraha.prj.psafs.bl.core.common.mail;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.util.mail.BCiCommonMailService;
import com.bcpraha.common.util.mail.BCiMailDataCommand;
import com.bcpraha.common.util.mail.BCiMailExecutor;

/**
 * <p>
 * Title: {@link BCcMailExecutor}
 * </p>
 * <p>
 * Description: Mail executor implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @date 10. 3. 2014 11:05:41
 * @version $Rev$
 *
 */
@Service
public class BCcMailExecutor implements BCiMailExecutor {

	@Override
	public <T extends BCiOutputDataObject> void sendEmail(BCiCommonMailService<T> aMailService, BCiMailDataCommand<T> aMailDataCommand) {
		aMailService.sendEmail(aMailDataCommand);
	}

}
