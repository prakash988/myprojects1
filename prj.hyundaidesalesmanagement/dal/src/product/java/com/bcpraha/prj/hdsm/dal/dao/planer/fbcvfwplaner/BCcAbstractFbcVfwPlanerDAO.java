package com.bcpraha.prj.hdsm.dal.dao.planer.fbcvfwplaner;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

import java.util.List;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;

import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.hdsm.dal.dao.planer.vfwplaner.BCiAbstractVfwPlanerDAO;
import com.bcpraha.prj.hdsm.dal.eo.planer.vfwplaner.BCcModellSetVfwEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcAbstractFbcVfwPlanerDAO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ladislav.nagy
 * @date 19.10.2021 0:03
 */
public class BCcAbstractFbcVfwPlanerDAO extends BCcCommonDAO implements BCiAbstractFbcVfwPlanerDAO {

	@Override
	public List<BCcModellSetVfwEO> getPlanerModellSetListForYear(Integer aJahr) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcModellSetVfwEO.class, "modellSet");
		criteria.createAlias(resolvePropertyName("modellSet", BCcgEOMetadata.MODELL_SET_EO.MODELL_SET_GRUPPE), "msg");
		criteria.add(Restrictions.eq(resolvePropertyName("msg", BCcgEOMetadata.MODELL_SET_GRUPPE_EO.JAHR), aJahr));
		criteria.add(Restrictions.eq(resolvePropertyName("msg", BCcgEOMetadata.MODELL_SET_GRUPPE_EO.NUTZUNG_TYPE), BCnModellSetGruppe.FBC_VFW.getItemCode()));
		criteria.addOrder(Order.asc(BCcgEOMetadata.MODELL_SET_LW_EO.SORTING_INDEX));
		return findAll(criteria);
	}
}
