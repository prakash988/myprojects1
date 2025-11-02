package com.bcpraha.prj.hdsm.dal.eo.planer.fbcvfwplaner;

import javax.persistence.Table;

import org.hibernate.annotations.Immutable;

import com.bcpraha.prj.hdsm.dal.eo.planer.BCcAbstractPlanerBestellungEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcVFbcVfwBestellung2021EO}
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
 * @date 19.10.2021 0:23
 */
@Immutable
@javax.persistence.Entity
@Table(name = BCcgDbMetadata.V_FBC_VFW_BESTELLUNG_2021_ENTITY.ENTITY_NAME)
public class BCcVFbcVfwBestellung2021EO extends BCcAbstractPlanerBestellungEO {

	private static final long serialVersionUID = 907203960632129995L;
}
