package com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential;

import com.bcpraha.common.common.enums.annotation.PlEnum;

/**
 * <p>
 * Title: {@link BCnPotentialVolumeCreationType}
 * </p>
 * <p>
 * Description: Potential base volume creation type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.09.2021 14:15
 */
@PlEnum(generateConstants = true)
public enum BCnPotentialVolumeCreationType {
	NEW, COPY
}
