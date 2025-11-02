package com.bcpraha.prj.hdsm.dal.eo.planer.lwplaner;

import javax.persistence.Table;

import org.hibernate.annotations.Immutable;

import com.bcpraha.prj.hdsm.dal.eo.planer.BCcAbstractPlanerBestellungEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcVLwBestellung2020EO}
 * </p>
 * <p>
 * Description: Entity representing Bestellungen that are used (=counted) by LW-Planer 2020.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ladislav.nagy
 * @date 20.04.2020 23:42
 */
@Immutable
@javax.persistence.Entity
@Table(name = BCcgDbMetadata.V_LW_BESTELLUNG_2020_ENTITY.ENTITY_NAME)
public class BCcVLwBestellung2020EO extends BCcAbstractPlanerBestellungEO {

	private static final long serialVersionUID = 363324356250049981L;
}
