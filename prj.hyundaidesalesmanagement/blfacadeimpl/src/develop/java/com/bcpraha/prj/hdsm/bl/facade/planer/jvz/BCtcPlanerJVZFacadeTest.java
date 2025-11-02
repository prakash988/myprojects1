package com.bcpraha.prj.hdsm.bl.facade.planer.jvz;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCiAbstractPlanerFacade;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCiPlanerBenutzerTestParameter;
import com.bcpraha.prj.hdsm.bl.facade.planer.lwplaner.lwplaner2019.BCiLwPlaner2019Facade;
import com.bcpraha.prj.hdsm.bl.facade.planer.vfwplaner.vfwplaner2019.BCiVfwPlaner2019Facade;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiJvzEinstufungHistorieOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCcgdPlanerModifyJvzITO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerJvzEinstufungHistorieOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCigdPlanerModifyJvzITO;
import com.bcpraha.prj.hdsm.dal.dao.haendler.BCiHaendlerJvzDAO;
import com.bcpraha.prj.hdsm.dal.eo.jvz.BCcHaendlerJvzEinstufungEO;

/**
 * <p>
 * Title: {@link BCtcPlanerJVZFacadeTest}
 * </p>
 * <p>
 * Description: Planer facade test for JVZ facade methods
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 2/22/2019 10:58 AM
 */
public class BCtcPlanerJVZFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiLwPlaner2019Facade lwPlanerFacade;

	@Autowired
	private BCiVfwPlaner2019Facade vfwPlanerFacade;

	@Autowired
	private BCiHaendlerJvzDAO jvzDAO;

	private BCiPlanerFacadeJVZTestParameter planerFacadeJVZTestParameter;

	/**
	 * Constructs {@link BCtcPlanerJVZFacadeTest}
	 *
	 * @param aBCiPlanerFacadeJVZTestParameter Test parameter
	 */

	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsPlanerFacadeJVZTestParameterProvider.class)
	public BCtcPlanerJVZFacadeTest(BCiPlanerFacadeJVZTestParameter aBCiPlanerFacadeJVZTestParameter) {
		super();
		planerFacadeJVZTestParameter = aBCiPlanerFacadeJVZTestParameter;
	}

	/**
	 * Test modify jvz einstufung
	 */
	@Test
	public void testModifyJVZEinstufung() {

		// Test parameters
		BCiPlanerJVZEinstufungTestParameter jvzTestParameter = planerFacadeJVZTestParameter.getPlanerJVZEinstufungTestParameter();
		BCiPlanerBenutzerTestParameter benutzerTestParameter = planerFacadeJVZTestParameter.getPlanerBenutzerTestParameter();

		BCiAbstractPlanerFacade planerFacade = getPlanerFacade(planerFacadeJVZTestParameter.getModellSetGruppe());

		List<BCiPlanerJvzEinstufungHistorieOTO> jvzHistoryBefore = planerFacade.getPlanerJvzEinstufungHistorie(
				benutzerTestParameter.getIdHaendler(),
				jvzTestParameter.getJahr()
		);

		Assert.assertEquals(
				jvzTestParameter.getExpectedJVZEinstufungHistoryCountBeforeInsert(),
				jvzHistoryBefore.size());

		BCigdPlanerModifyJvzITO modifyJvzITO = new BCcgdPlanerModifyJvzITO();
		modifyJvzITO.setJvzEinstufungLw(new Long(jvzTestParameter.getJvzEinstufungLw()));
		modifyJvzITO.setJvzEinstufungVfw(new Long(jvzTestParameter.getJvzEinstufungVfw()));
		modifyJvzITO.setJvzEinstufungVb(new Long(jvzTestParameter.getJvzEinstufungVb()));
		modifyJvzITO.setIdBenutzer(benutzerTestParameter.getIdBenutzer());
		modifyJvzITO.setBegruendung(jvzTestParameter.getBegruendung());
		modifyJvzITO.setJahr(jvzTestParameter.getJahr());
		modifyJvzITO.setIdHaendler(benutzerTestParameter.getIdHaendler());
		modifyJvzITO.setChangeTimestamp(new Date().getTime());

		// Modify JVZ
		planerFacade.modifyPlanerJvzEinstufung(modifyJvzITO);

		// JVZ Einstufung history test
		List<BCiPlanerJvzEinstufungHistorieOTO> jvzHistoryAfterUpdate = planerFacade
				.getPlanerJvzEinstufungHistorie(
				benutzerTestParameter.getIdHaendler(),
				jvzTestParameter.getJahr());

		BCiJvzEinstufungHistorieOTO jvzEinstufungHistory = jvzHistoryAfterUpdate.get(0);

		Assert.assertEquals(jvzEinstufungHistory.getJvzEinstufungLw(), jvzTestParameter.getJvzEinstufungLw());
		Assert.assertEquals(jvzEinstufungHistory.getJvzEinstufungVfw(), jvzTestParameter.getJvzEinstufungVfw());
		Assert.assertEquals(jvzEinstufungHistory.getJvzEinstufungVb(), jvzTestParameter.getJvzEinstufungVb());
		Assert.assertEquals(jvzEinstufungHistory.getBegrundung(), jvzTestParameter.getBegruendung());

		// JVZ Einstufung Test

		BCcHaendlerJvzEinstufungEO jvzEinstufung = jvzDAO.getJvzEinstufung(
				benutzerTestParameter.getIdHaendler(),
				jvzTestParameter.getJahr());

		Assert.assertEquals(jvzEinstufung.getJvzEinstufungLw(), jvzTestParameter.getJvzEinstufungLw());
		Assert.assertEquals(jvzEinstufung.getJvzEinstufungVfw(), jvzTestParameter.getJvzEinstufungVfw());
		Assert.assertEquals(jvzEinstufung.getJvzEinstufungVb(), jvzTestParameter.getJvzEinstufungVb());
		Assert.assertEquals(jvzEinstufung.getBegruendung(), jvzTestParameter.getBegruendung());

		// Check size of JVZ history after update
		Assert.assertEquals(
				jvzTestParameter.getExpectedJVZEinstufungHistoryCountAfterInsert(),
				jvzHistoryAfterUpdate.size());
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return planerFacadeJVZTestParameter;
	}

	private BCiAbstractPlanerFacade getPlanerFacade(BCnModellSetGruppe aModellSetGruppe) {
		return BCnModellSetGruppe.LW == aModellSetGruppe ? lwPlanerFacade : vfwPlanerFacade;
	}
}
