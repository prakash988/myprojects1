package com.bcpraha.prj.hdsm.bl.facade.planer.vfwfillialenplaner.job;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.hdsm.bl.core.planer.BCiAbstractPlanerCore;
import com.bcpraha.prj.hdsm.bl.core.planer.fbcvfwplaner.fbcvfwplaner2021.BCiFbcVfwPlaner2021Core;
import com.bcpraha.prj.hdsm.bl.core.planer.vfwfillialenplaner.BCiVfwFillialenPlanerCore;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCcAbstractPlanerAktuellesErgebnisService;
import com.bcpraha.prj.hdsm.bl.facade.planer.fbcvfwplaner.BCiFbcVfwPlanerAktuelleErgebnisService;
import com.bcpraha.prj.hdsm.bl.facade.planer.vfwfillialenplaner.BCiVfwFilialenPlanerAktuelleErgebnisService;

/**
 * <p>
 * Title: {@link BCcVfwFilialenPlanerAktuelleErgebnisService}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vaclav.pustejovsky
 * @date 21.03.2022 12:20
 */
@Service
public class BCcVfwFilialenPlanerAktuelleErgebnisService extends BCcAbstractPlanerAktuellesErgebnisService
		implements BCiVfwFilialenPlanerAktuelleErgebnisService {

	@Autowired
	private BCiVfwFillialenPlanerCore vfwFillialenPlanerCore;

	@Override
	protected BCiAbstractPlanerCore getAbstractPlanerCore() {
		return vfwFillialenPlanerCore;
	}

	@Override
	protected String getNutzungTyp() {
		return "VFW-FILIALEN";
	}

}

