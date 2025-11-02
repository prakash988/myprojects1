package com.bcpraha.prj.hdsm.bl.facade.common.async;

import java.util.Calendar;

import com.bcpraha.prj.hdsm.bl.common.async.BCcHdsmProcessContext;
import com.bcpraha.prj.hdsm.bl.common.async.BCiHdsmProcessContext;
import com.bcpraha.prj.hdsm.bl.common.system.BCnProcessType;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;

/**
 * <p> Title: {@link BCsProcessContextFactoryUtils} </p> <p> Description: Methods for asynchronous process context initialization </p> <p>
 * Copyright: Copyright (c) 2013 Baader Computer </p> <p> Company: Baader Computer </p>
 *
 * @author martin.krcmar, Stefan Felber
 * @version $Rev$
 * @date 9.10.2013 8:56:06, 09.04.2019 13:35:31
 */
public class BCsProcessContextFactoryUtils {

	/**
	 * @param aCurrentBenutzer currently logged user
	 * @param aProcessName process name to be e.g. displayed in browse processes (manager of asynchronous processes)
	 * @param aIsVisibleInManager <code>true</code> if the process should be visible in the process manager.
	 * @param aProcessType process type (e.g. Data Import, LW Planer evaluation, etc.) - it might be null if the process should not be visible in
	 * the process manager
	 * @return initialized process context
	 */
	public static BCiHdsmProcessContext createProcessContext(
			final BCiSessionBenutzer aCurrentBenutzer,
			final String aProcessName,
			final Boolean aIsVisibleInManager,
			final BCnProcessType aProcessType) {

		BCiHdsmProcessContext context = new BCcHdsmProcessContext(
				aProcessName,
				aCurrentBenutzer.getBenutzerDisplayName(),
				Calendar.getInstance().getTime(),
				aCurrentBenutzer.getCurrentBenutzerRole().getText(),
				aCurrentBenutzer.getCurrentBenutzerRole().getItemCode(),
				aIsVisibleInManager,
				aProcessType
		);

		return context;
	}

	/**
	 * @param aCurrentBenutzer currently logged user
	 * @return initialized process context
	 */
	public static BCiHdsmProcessContext createProcessContext(final BCiSessionBenutzer aCurrentBenutzer) {
		BCiHdsmProcessContext context = new BCcHdsmProcessContext(
				null,
			  aCurrentBenutzer.getBenutzerDisplayName(),
				Calendar.getInstance().getTime(),
				aCurrentBenutzer.getCurrentBenutzerRole().getText(),
				aCurrentBenutzer.getCurrentBenutzerRole().getItemCode(),
				false,
				null);

		return context;
	}
}
