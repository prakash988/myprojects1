package com.bcpraha.prj.hdsm.bl.core.anfrage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;
import com.bcpraha.common.spring.common.core.BCcAbstractCommonCore;
import com.bcpraha.common.util.common.BCsExceptionFactory;
import com.bcpraha.prj.hdsm.bl.common.BCsApplicationConfiguration;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageEmailNotificationType;
import com.bcpraha.prj.hdsm.bl.common.util.BCsHMDDateUtils;
import com.bcpraha.prj.hdsm.dal.dao.anfrage.BCiAnfrageEmailDAO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzEO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzEmailBenachrichtEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;

/**
 * <p>
 * Title: {@link BCcAnfrageEmailCore}
 * </p>
 * <p>
 * Description: Anfrage core methods implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 22-08-2023 12:41
 */
@Service
public class BCcAnfrageEmailCore extends BCcAbstractCommonCore implements BCiAnfrageEmailCore{

	private static final String HNUMMER = "{KULANZ.HNUMMER}";
	private static final String HDL_NAME = "{KULANZ.HDL_NAME}";
	private static final String NUMMER = "{KULANZ.NUMMER}";
	private static final String BEREICH = "{KULANZ.BEREICH}";
	private static final String TYP = "{KULANZ.TYP}";
	private static final String ANLASS = "{KULANZ.ANLASS}";
	private static final String CREATE_USER = "{KULANZ.CREATE_USER}";
	private static final String CREATE_DATE = "{KULANZ.CREATE_DATE}";
	private static final String STATUS = "{KULANZ.STATUS}";
	private static final String CHANGE_USER = "{KULANZ.CHANGE_USER}";
	private static final String CHANGE_DATE = "{KULANZ.CHANGE_DATE}";
	private static final String LINK = "{KULANZ.LINK}";
	private static final String STICHWORT = "{KULANZ.STICHWORT}";

	@Autowired
	private BCiAnfrageEmailDAO anfrageEmailDao;

	@Override
	public void saveKulanzEmailEntity(final BCcKulanzEmailBenachrichtEO aEmailEntity) {
		// If the user should be informed more times about the same Kulanz, we remove the old
		// notifications
		this.anfrageEmailDao.deleteOldKulanzEmailEntity(aEmailEntity.getEmail(), aEmailEntity.getKulanz());

		// save only the actual one
		this.anfrageEmailDao.insertKulanzEmailEntity(aEmailEntity);
	}

	@Override
	public Map<BCnAnfrageEmailNotificationType, List<BCcKulanzEmailBenachrichtEO>> getKulanzEmailBenachrichtigungList(final String aEmail) {
		Map<BCnAnfrageEmailNotificationType, List<BCcKulanzEmailBenachrichtEO>> result = new HashMap<>();

		List<BCcKulanzEmailBenachrichtEO> kulanzEmailBenachrichtigungList = this.anfrageEmailDao.getKulanzEmailBenachrichtigungList(aEmail);

		List<BCcKulanzEmailBenachrichtEO> mapItem = null;
		BCnAnfrageEmailNotificationType processedType = null;
		for (BCcKulanzEmailBenachrichtEO benachrichtEO : kulanzEmailBenachrichtigungList) {
			if (!Objects.equals(benachrichtEO.getBenachrichtigungTyp(), processedType)) {
				processedType = benachrichtEO.getBenachrichtigungTyp();
				mapItem = new ArrayList<>();
				result.put(processedType, mapItem);
			}

			if (mapItem == null) {
				throw BCsExceptionFactory.illegalStateException("Map not found.", null);
			}

			mapItem.add(benachrichtEO);
		}

		return result;
	}

	@Override
	public Map<String, Object> initializeParamMap(final BCcKulanzEO aKulanzEntity) {
		Map<String, Object> paramMap = new HashMap<>();
		BCcHaendlerEO haendlerEO = aKulanzEntity.getHaendler();
		paramMap.put(HNUMMER, aKulanzEntity.getHaendler().getNummer());
		paramMap.put(HDL_NAME, BCsCommonUtils.concatenateValues(haendlerEO.getName1() , haendlerEO.getName2(), haendlerEO.getName3()));
		paramMap.put(NUMMER, aKulanzEntity.getNummer());
		//paramMap.put(BEREICH, BCsLocalizator.getText(aKulanzEntity.getKulanzAnlass().getBereich().getLocalizationKey()));
		paramMap.put(TYP, aKulanzEntity.getKulanzAnlass().getKulanzTyp().getBezeichnung());
		paramMap.put(ANLASS, aKulanzEntity.getKulanzAnlass().getBezeichnung());
		//paramMap.put(STICHWORT, aKulanzEntity.getStichwort() != null ? aKulanzEntity.getStichwort() : "");
		paramMap.put(CREATE_USER, aKulanzEntity.getCreateUser().getNachName());
		paramMap.put(CREATE_DATE, BCsHMDDateUtils.formatToStringWithTime(aKulanzEntity.getCreateDate()));
		paramMap.put(STATUS, BCsLocalizator.getText(aKulanzEntity.getStatus().getLocalizationKey()));
		paramMap.put(CHANGE_USER, aKulanzEntity.getChangeUser().getNachName());
		paramMap.put(CHANGE_DATE, BCsHMDDateUtils.formatToStringWithTime(aKulanzEntity.getChangeDate()));

		/* HPTASK martin.krcmar 26.7.2013 14:32:58 Change to some constants */
		paramMap.put(LINK, "<a href=\"" + BCsApplicationConfiguration.getServerUrl() + "?TABS=DKU-" + aKulanzEntity.getIdKulanz() + "\">"
				+ BCsLocalizator.getText(BCsResourceManagementUtils.createDummyResourceKey("$$Direkt zum Kulanzantrag##")) + "</a>");

		return paramMap;
	}

	@Override
	public void deleteKulanzEmailNotification(final String aEmail) {
		this.anfrageEmailDao.deleteKulanzEmailNotification(aEmail);
	}
}
