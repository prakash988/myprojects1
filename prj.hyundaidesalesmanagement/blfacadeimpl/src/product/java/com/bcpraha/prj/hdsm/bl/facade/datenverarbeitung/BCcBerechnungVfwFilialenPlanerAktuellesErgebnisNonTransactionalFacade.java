package com.bcpraha.prj.hdsm.bl.facade.datenverarbeitung;

import java.util.Calendar;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.common.BCsExceptionFactory;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.facade.planer.vfwfillialenplaner.BCiVfwFilialenPlanerAktuelleErgebnisService;
import com.bcpraha.prj.hdsm.bl.facade.planer.vfwfillialenplaner.BCiVfwFillialenPlanerFacade;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCiDatenverarbeitungConfigurationITO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCiDatenverarbeitungProgressInfoOTO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCigdDatenverarbeitungProgressInfoOTO;

/**
 * <p>
 * Title: {@link BCcBerechnungVfwFilialenPlanerAktuellesErgebnisNonTransactionalFacade}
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
 * @date 21.03.2022 12:15
 */
@Service
public class BCcBerechnungVfwFilialenPlanerAktuellesErgebnisNonTransactionalFacade extends BCcBerechnungPlanerAktuellesErgebnisNonTransactionalFacade
		implements BCiBerechnungVfwFilialenPlanerAktuellesErgebnisNonTransactionalFacade {

	@Autowired
	private BCiVfwFilialenPlanerAktuelleErgebnisService vfwFilialenPlanerAktuelleErgebnisService;

	@Autowired
	private BCiVfwFillialenPlanerFacade vfwFilialenPlanerFacade;

	@Override
	protected void checkPermissionToStartDatenverarbeitung() {
		/* HPTASK Stefan Felber 09.04 17:09:20  IMPLEMENT */
	}

	@Override
	protected String getAsyncProcessName() {
		return "Calculate VFW-Filialen-Planer aktuelle Ergebnis";
	}

	@Override
	public BCiDatenverarbeitungProgressInfoOTO doDatenverarbeitung(
			BCcProcessTask<BCigdDatenverarbeitungProgressInfoOTO> aProcessTask, BCiDatenverarbeitungConfigurationITO aConfiguration) {

		BCiDatenverarbeitungProgressInfoOTO result = doPlanerDatenverarbeitung(
				aProcessTask,
				vfwFilialenPlanerAktuelleErgebnisService,
				BCnModellSetGruppe.VFW_FILLIALEN);

		int currentJahr = Calendar.getInstance().get(Calendar.YEAR);
		switch (currentJahr) {
		case 2022:
			vfwFilialenPlanerFacade.createVfwFillialenPlanerReportSync(2022);
			break;
		default:
			throw BCsExceptionFactory.illegalArgumentException("Unsupported year.", null);
		}

		return result;
	}
}

