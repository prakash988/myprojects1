package com.bcpraha.prj.sdbp.bl.facade.session;

import java.util.Locale;
import java.util.TimeZone;

import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.prj.sdbp.bl.common.system.BCnMandant;
import com.bcpraha.prj.sdbp.bl.common.system.BCnUserRole;

/**
 * <p>
 * Title: {@link BCiSessionInternalFacade}
 * </p>
 * <p>
 * Description: Session internal facade - for internal usage (e.g. jobs,ws etc.)
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.03.2021 16:20
 */
@Validated
public interface BCiSessionInternalFacade extends BCiSessionFacade {

	/**
	 * Logs user in
	 *
	 * @param aUsername username
	 * @param aUserRole User role
	 * @param aMandant Mandant
	 * @param aUserLocale user locale
	 * @param aUserTimeZone Time zone of the user
	 */
	void login(
			@NotNull String aUsername,
			@NotNull BCnUserRole aUserRole,
			@NotNull BCnMandant aMandant,
			@NotNull Locale aUserLocale,
			@NotNull TimeZone aUserTimeZone);


}
