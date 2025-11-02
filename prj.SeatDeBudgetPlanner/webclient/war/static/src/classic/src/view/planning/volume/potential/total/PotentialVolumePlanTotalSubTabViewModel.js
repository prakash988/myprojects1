/**
 * Potential Volume Plan Total SubTab View Model
 *
 * @author solan
 * @since 12-Oct-21
 */

Ext.define('SDBP.view.planning.volume.potential.total.PotentialVolumePlanTotalSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpPotentialVolumePlanTotalSubTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.data.GridStore',
	],

	uses: [
		// 'SDBP.modelGen.planning.volume.potential.PotentialVolumePlanCarModelDataOTOModel',
		'SDBP.modelGen.planning.volume.potential.PotentialVolumePlanCarModelItemOTOModel',
		'SDBP.modelGen.planning.volume.potential.PotentialVolumePlanTotalDataOTOModel'
	],

	stores: {
		carModelListStore: {
			type: 'bcGridStore',
			model: SDBP.modelGen.planning.volume.potential.PotentialVolumePlanCarModelItemOTOModel,
			grouper: {
				property: 'carBrand',
				groupFn: function(val) {
					return val.get('carBrand').id;
				}
			},
		},
	},

	formulas: {
		carModelListHidden: {
			bind: {
				currentSelectedList: '{currentSelectedList}',
				selectedSectionList: '{planTotalData.' + SDBP.modelGen.planning.volume.potential.PotentialVolumePlanTotalDataOTOModel.metadata.selectedPotentialVolumePlanningSectionList.name + '}',
			},
			get: function (data) {
				let result = false;
				const currentSelectedListLength = data.currentSelectedList.length;
				const selectedSectionListLength = data.selectedSectionList.length;
				if (currentSelectedListLength === selectedSectionListLength) {
					if (currentSelectedListLength !== 0) {
						for (let i = 0; i < currentSelectedListLength; i++) {
							if (i !== data.selectedSectionList.findIndex((item) => item === data.currentSelectedList[i])) {
								result = true
								break;
							}
						}
					}
				} else {
					result = true;
				}
				return result;
			}
		},
		// actualPlannedDeltaHidden: {
		// 	bind:{
		// 		actualPlannedDeltaSupported: '{' + SDBP.modelGen.planning.volume.potential.PotentialVolumePlanCarModelDataOTOModel.metadata.actualPlannedDeltaSupported.name +'}'
		// 	},
		// 	get: function (isSupported) {
		// 		return !isSupported
		// 	}
		// },
		// actualPlannedDeltaHidden: {
		// 	bind:{
		// 		actualPlannedDeltaSupported: '{' + SDBP.modelGen.planning.volume.potential.PotentialVolumePlanCarModelDataOTOModel.metadata.actualPlannedDeltaSupported.name +'}'
		// 	},
		// 	get: function (isSupported) {
		// 		return !isSupported
		// 	}
		// },
		// actualPlannedDeltaHidden: {
		// 	bind:{
		// 		actualPlannedDeltaSupported: '{' + SDBP.modelGen.planning.volume.potential.PotentialVolumePlanCarModelDataOTOModel.metadata.actualPlannedDeltaSupported.name +'}'
		// 	},
		// 	get: function (isSupported) {
		// 		return !isSupported
		// 	}
		// },
		// actualPlannedDeltaHidden: {
		// 	bind:{
		// 		actualPlannedDeltaSupported: '{' + SDBP.modelGen.planning.volume.potential.PotentialVolumePlanCarModelDataOTOModel.metadata.actualPlannedDeltaSupported.name +'}'
		// 	},
		// 	get: function (isSupported) {
		// 		return !isSupported
		// 	}
		// },
	},

	data: {
		planTotalData: undefined,
		currentSelectedList: [],
		slaveTabMode: undefined,
		carModelData: undefined,
	}
});
