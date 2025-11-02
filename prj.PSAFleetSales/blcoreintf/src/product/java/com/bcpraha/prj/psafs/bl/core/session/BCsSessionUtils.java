package com.bcpraha.prj.psafs.bl.core.session;

import com.bcpraha.common.util.mdc.BCsMDC;

/**
 * <p>
 * Title: {@link BCsSessionUtils}
 * </p>
 * <p>
 * Description: Session utilities
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 21.3.2013 21:23:35
 * @version $Rev:$
 */
public final class BCsSessionUtils {

	private static final String PROXY_SESSION_ID = "PROXY_SESSION";

	/**
	 * Constructs {@link BCsSessionUtils}
	 */
	private BCsSessionUtils() {
		super();
	}

	/**
	 * Clones the session and puts the clone to MDC
	 * 
	 * @param aSession a session
	 */
	public static void putSessionCopy2MDC(BCiSession aSession) {
		Object sessionCopy = aSession.clone();
		BCsMDC.put(PROXY_SESSION_ID, sessionCopy);
	}

	/**
	 * Gets the session from the MDC
	 * 
	 * @return the stored session
	 */
	static BCiSession getSessionFromMDC() {
		return BCsMDC.get(PROXY_SESSION_ID);
	}
}
