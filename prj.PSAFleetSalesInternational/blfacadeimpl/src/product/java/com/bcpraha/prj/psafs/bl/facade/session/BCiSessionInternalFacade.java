package com.bcpraha.prj.psafs.bl.facade.session;

import java.util.TimeZone;

import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;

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
	 * @param aMarketCode the market code
	 * @param aMandant Mandant
	 * @param aUserTimeZone Time zone of the user
	 */
	void login(
			@NotNull String aUsername,
			@NotNull BCnUserRole aUserRole,
			@NotNull String aMarketCode,
			BCnMandant aMandant,
			@NotNull TimeZone aUserTimeZone);

	/**
	 * Logs in the user currently logged with ldap
	 *
	 * @param aUserRole user role
	 * @param aMarketCode market code
	 * @param aMandant mandant
	 */
	void login(@NotNull BCnUserRole aUserRole, @NotNull String aMarketCode, BCnMandant aMandant);

}
