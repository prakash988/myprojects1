package com.bcpraha.prj.hdsm.dal.dao.haendler;

import java.util.List;

import org.xmlsoap.schemas.soap.encoding.Int;

import com.bcpraha.prj.hdsm.bl.common.haendler.BCnEmailRegistrationType;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcEmailRegistrationEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcEmailRegistrationTypEO;

/**
 * <p>
 * Title: {@link BCiEmailRegistrationDAO}
 * </p>
 * <p>
 * Description: BCiEmailRegistrationDAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 07.08.2020 13:45
 */
public interface BCiEmailRegistrationDAO {

	BCcEmailRegistrationEO getEmailRegistration(Long aEmailRegistrationId);

	BCcEmailRegistrationEO insertEmailRegistration(BCcEmailRegistrationEO aEmailRegistrationEO);

	void updateEmailRegistration(BCcEmailRegistrationEO aEmailRegistrationEO);

	List<BCcEmailRegistrationEO> getHaendlerEmailRegistration(Long aIdHaendler);

	void deleteEmailRegistration(BCcEmailRegistrationEO aEmailRegistrationEO);

	BCcEmailRegistrationTypEO getEmailRegistrationTypByCode(BCnEmailRegistrationType type);

	List<String> getHaendlerEmailRegistrationEmail(Long aIdHaendler);

	List<String> getHaendlerEmailRegistrationGruppeEmail(Long aIdHaendler, int aJahr);
}
