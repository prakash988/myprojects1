package com.bcpraha.prj.hdsm.dal.eo.planer.vfwplaner;

import javax.persistence.Table;

import org.hibernate.annotations.Immutable;

import com.bcpraha.prj.hdsm.dal.eo.planer.BCcAbstractPlanerBestellungEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcVVfwBestellung2019EO}
 * </p>
 * <p>
 * Description: Entity representing Bestellungen that are used (=counted) by VFW-Planer 2019.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ladislav.nagy
 * @date 04.05.2020 23:48
 */
@Immutable
@javax.persistence.Entity
@Table(name = BCcgDbMetadata.V_VFW_BESTELLUNG_2019_ENTITY.ENTITY_NAME)
public class BCcVVfwBestellung2019EO extends BCcAbstractPlanerBestellungEO {

	private static final long serialVersionUID = -596979572012995842L;
}
