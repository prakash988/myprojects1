/**
 * Car Model Set detail ViewModel
 *
 * @author ilja.meleskevic
 * @since 25/07/2023
 */
Ext.define('SDBP.view.carModelSet.detail.CarModelSetDetailViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpCarModelSetDetailViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.data.TreeStore',
		'BC.model.KeyValueModel',
		'BC.model.PrimitiveValueModel',
		'BC.store.KeyValueStore',
		'BC.store.PrimitiveValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'SDBP.i18n',
		'SDBP.modelGen.admin.car.AvailableCarModelSetMemberItemOTOModel',
		'SDBP.modelGen.admin.car.CarModelSetDetailOTOModel',
		'SDBP.modelGen.admin.car.CarModelSetMemberItemOTOModel'
	],
	stores: {
		availableYearStore: {
			type: 'bcPrimitiveValueStore',
			tContext: '{tContext}',
			url: 'carmodel/getAvailableYearList.json',
			model: 'BC.model.PrimitiveValueModel',
			addEmptyValue: false,
			proxy: {
				extraParams: {
					carModelSetId: '{carModelSetId}',
					planningInstrumentType: '{carModelSetDetail.planningInstrumentType}'
				}
			}
		},
		availablePlanningInstrumentTypeStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'carmodel/getAvailablePlanningInstrumentTypeList.json',
			model: 'BC.model.KeyValueModel',
			addEmptyValue: false,
			proxy: {
				extraParams: {
					carModelSetId: '{carModelSetId}',
					year: '{carModelSetDetail.year}'
				}
			}
		},
		carModelSetListStore: {
			type: 'bcKeyValueStore',
			model: 'SDBP.modelGen.admin.car.CarModelSetMemberItemOTOModel',
			proxy: {
				type: 'memory',
			}
		},
		carModelSetListSearchStore: {
			type: 'bcTreeStore',
			url: 'carmodel/getAvailableCarModelSetMemberItemList.json',
			proxy: {
				extraParams: {
					carModelSetId: '{carModelSetId}',
				},
				reader: {
					rootProperty: function (data) {
						return data.data || data.childrenList;
					}
				}
			},
			fields: [
				{
					name: 'id',
					mapping: SDBP.modelGen.admin.car.AvailableCarModelSetMemberItemOTOModel.metadata.itemIdentifier.name
				},
				{ name: 'checked', defaultValue: false }]
		},
	},
	formulas: {
		tabTitle: {
			bind: '{carModelSetDetail.' + SDBP.modelGen.admin.car.CarModelSetDetailOTOModel.metadata.year.name + '}',
			get: function (val) {
				let title = SDBP.i18n.text.view.carModelSet.detail.CarModelSetDetail.TITLE;
				if (val) {
					title += ' - ' + val;
				}
				return title;
			}
		}
	},

	data: {
		sourceCarModelSetId: null,
		carModelSetId: null,
		/** @type {SDBP.admin.car.CarModelSetDetailOTO | null} carModelSetDetail */
		carModelSetDetail: null,

		tabMode: BC.utils.BehaviorUtils.modes.view,

	}
});