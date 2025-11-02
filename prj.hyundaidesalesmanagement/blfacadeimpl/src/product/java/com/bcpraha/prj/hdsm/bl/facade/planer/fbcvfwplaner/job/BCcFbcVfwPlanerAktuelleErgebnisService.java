package com.bcpraha.prj.hdsm.bl.facade.planer.fbcvfwplaner.job;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.hdsm.bl.core.planer.BCiAbstractPlanerCore;
import com.bcpraha.prj.hdsm.bl.core.planer.fbcvfwplaner.fbcvfwplaner2021.BCiFbcVfwPlaner2021Core;
import com.bcpraha.prj.hdsm.bl.core.planer.fbcvfwplaner.fbcvfwplaner2023.BCiFbcVfwPlaner2023Core;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCcAbstractPlanerAktuellesErgebnisService;
import com.bcpraha.prj.hdsm.bl.facade.planer.fbcvfwplaner.BCiFbcVfwPlanerAktuelleErgebnisService;

/**
 * <p>
 * Title: {@link BCcFbcVfwPlanerAktuelleErgebnisService}
 * </p>
 * <p>
 * Description: Core service which is responsible for calculating of aktuelle ergebnis for VFW.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 19.10.2021
 */
@Service
public class BCcFbcVfwPlanerAktuelleErgebnisService extends BCcAbstractPlanerAktuellesErgebnisService
		implements BCiFbcVfwPlanerAktuelleErgebnisService {

	@Autowired
	private BCiFbcVfwPlaner2023Core fbcVfwPlanerCore;

	@Override
	protected BCiAbstractPlanerCore getAbstractPlanerCore() {
		return fbcVfwPlanerCore;
	}

	@Override
	protected String getNutzungTyp() {
		return "FBC-VFW";
	}

}
