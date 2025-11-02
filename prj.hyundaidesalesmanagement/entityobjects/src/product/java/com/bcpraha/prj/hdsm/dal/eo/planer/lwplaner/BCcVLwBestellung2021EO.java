package com.bcpraha.prj.hdsm.dal.eo.planer.lwplaner;

import javax.persistence.Table;

import org.hibernate.annotations.Immutable;

import com.bcpraha.prj.hdsm.dal.eo.planer.BCcAbstractPlanerBestellungEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcVLwBestellung2021EO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ladislav.nagy
 * @date 17.12.2020 12:52
 */
@Immutable
@javax.persistence.Entity
@Table(name = BCcgDbMetadata.V_LW_BESTELLUNG_2021_ENTITY.ENTITY_NAME)
public class BCcVLwBestellung2021EO extends BCcAbstractPlanerBestellungEO {

	private static final long serialVersionUID = 1101040505720544581L;
}
