/**
 * Potential Volume Plan Table ViewModel
 *
 * @author solan
 * @since 15-Oct-21
 */
Ext.define('SDBP.view.planning.volume.potential.PotentialVolumePlanTableViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpPotentialVolumeTableViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	uses: [
		'SDBP.modelGen.planning.volume.potential.PotentialVolumePlanCarModelDataOTOModel',
	],

	requires: [],

	formulas: {
		actualPlannedDeltaHidden: {
			bind: '{carModelData.' + SDBP.modelGen.planning.volume.potential.PotentialVolumePlanCarModelDataOTOModel.metadata.actualPlannedDeltaSupported.name + '}',
			get: function (isSupported) {
				return !isSupported
			}
		},
		actualVolumePortionHidden: {
			bind: '{carModelData.' + SDBP.modelGen.planning.volume.potential.PotentialVolumePlanCarModelDataOTOModel.metadata.actualVolumePortionSupported.name + '}',
			get: function (isSupported) {
				return !isSupported
			}
		},
		actualVolumeValueHidden: {
			bind: '{carModelData.' + SDBP.modelGen.planning.volume.potential.PotentialVolumePlanCarModelDataOTOModel.metadata.actualVolumeValueSupported.name + '}',
			get: function (isSupported) {
				return !isSupported
			}
		},
		plannedVolumeRateHidden: {
			bind: '{carModelData.' + SDBP.modelGen.planning.volume.potential.PotentialVolumePlanCarModelDataOTOModel.metadata.plannedVolumeRateSupported.name + '}',
			get: function (isSupported) {
				return !isSupported
			}
		},
		plannedVolumeValueHidden: {
			bind: '{carModelData.' + SDBP.modelGen.planning.volume.potential.PotentialVolumePlanCarModelDataOTOModel.metadata.plannedVolumeValueSupported.name + '}',
			get: function (isSupported) {
				return !isSupported
			}
		},
	},

	data: {}
});
