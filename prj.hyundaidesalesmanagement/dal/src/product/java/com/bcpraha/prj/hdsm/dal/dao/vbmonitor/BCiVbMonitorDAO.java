package com.bcpraha.prj.hdsm.dal.dao.vbmonitor;

import java.util.List;

import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCiVbMonitorBrowseItemOTO;
import com.bcpraha.prj.hdsm.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.hdsm.dal.eo.vbmonitor.BCcVBdMonitorVolumenbonusEO;
import com.bcpraha.prj.hdsm.dal.eo.vbmonitor.BCcVbBonusDefinitionEO;
import com.bcpraha.prj.hdsm.dal.eo.vbmonitor.BCcVbErreichungStufeEO;
import com.bcpraha.prj.hdsm.dal.eo.vbmonitor.BCcVbJahrEO;
import com.bcpraha.prj.hdsm.dal.eo.vbmonitor.BCcVbJvzStufeEO;
import com.bcpraha.prj.hdsm.dal.eo.vbmonitor.BCcVbPeriodeEO;

/**
 * <p>
 * Title: {@link BCiVbMonitorDAO}
 * </p>
 * <p>
 * Description: VB-Monitor DAO interface
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 7/15/2019 3:03 PM
 */
public interface BCiVbMonitorDAO extends BCiCommonDAO {

	/**
	 * Get List of haendler for VB-Monitor browse
	 *
	 * @param aDataFilter filter
	 * @return List of haendler data for VB-Monitor
	 */
	List<BCiVbMonitorBrowseItemOTO> getVbMonitorBrowseItemList(BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get Vb-monitor haendler
	 * @param aDataFilter a data filter
	 * @return count of all haendler for vb monitor
	 */
	Long getVbMonitorBrowseTotalCountOfHaendler(BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get VB-Monitor unique item from view V_BD_MONITOR_VOLUMENBONUS
	 * @param aIdHandler id haendler
	 *
	 * @return VBdMonitor EO
	 */
	BCcVBdMonitorVolumenbonusEO getVbMonitorBrowseUniqueItem(Long aIdHandler);

	/**
	 * Get List of VB bonus definition
	 *
	 * @return List of {@link BCcVbBonusDefinitionEO}
	 */
	List<BCcVbBonusDefinitionEO> getVbBonusDefinitionList();

	/**
	 * Get List of VB JVZ Stufe for specific jahr
	 *
	 * @param  aJahr id of jahr
	 * @return List of VB JVZ Stufe
	 */
	List<BCcVbJvzStufeEO> getVbJvzStufeList(Integer aJahr);

	/**
	 * Get List of VB Erreichung Stufe for specific jahr
	 *
	 * @param  aJahr id of jahr
	 * @return List of VB Erreichung Stufe
	 */
	List<BCcVbErreichungStufeEO> getVbErreichungStufeList(Integer aJahr);

	/**
	 * VB periode List
	 *
	 * @param aJahr id of jahr
	 * @return List of VB Periods
	 */
	List<BCcVbPeriodeEO> getVbPeriodeList(Integer aJahr);

	/**
	 * VB periode jahre List
	 *
	 * @return VB periode jahre List
	 */
	List<BCcVbJahrEO> getVbJahreList();
}
