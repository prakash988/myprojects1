/**
 * Car Model Set detail Controller
 *
 * @author ilja.meleskevic
 * @since 25/07/2023
 */
Ext.define('SDBP.view.carModelSet.detail.CarModelSetDetailController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.sdbpCarModelSetDetailController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'Ext.dom.Query',
		'SDBP.modelGen.admin.car.ChangedCarModelSetITOModel',
		'SDBP.modelGen.admin.car.NewCarModelSetITOModel'
	],
	onRefresh: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			tabMode = vm.get('tabMode'),
			url = (tabMode === BC.utils.BehaviorUtils.modes.create)
				? 'carmodel/readCarModelSetDetailForNew.json'
				: 'carmodel/readCarModelSetDetail.json';

		v.setLoading(true);
		const params = {};

		if (tabMode === BC.utils.BehaviorUtils.modes.view) {
			params.carModelSetId = vm.get('carModelSetId');
		} else if (!Ext.isEmpty(vm.get('sourceCarModelSetId'))) {
			params.sourceCarModelSetId = vm.get('sourceCarModelSetId');
		}

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				/** @type {SDBP.admin.car.CarModelSetDetailOTO} carModelSetDetail */
				const carModelSetDetail = result.data;

				if (result.success) {
					me.getView().down('bcMultiSelectorInner').getView().findPlugin('gridviewdragdrop').disable();
					vm.set('carModelSetDetail', carModelSetDetail);
				}
			}).always(v.setLoading.bind(v, false))
			.done();
		this.setInputStyles();
	},

	/**
	 * Sets transparent borders for inputs
	 */
	setInputStyles: function () {
		const fieldSets = Ext.dom.Query.select('fieldset');
		fieldSets.forEach((fieldSet) => {
			const selectedInputs = (Ext.dom.Query.select('.x-form-trigger-wrap', fieldSet));
			selectedInputs.forEach((el) => {
				el.setAttribute('style', 'border-top: transparent; border-left: transparent; border-right: transparent;')
			})
		});

	},

	onEdit: function () {
		const me = this,
			vm = me.getViewModel();
		vm.set('tabMode', BC.utils.BehaviorUtils.modes.edit);

		const dndPlugin = this.getView().down('bcMultiSelectorInner').getView().findPlugin('gridviewdragdrop').enable();
		if (dndPlugin) {
			dndPlugin.dragZone.unlock();
		}

	},

	onEditCancel: function () {
		const me = this;
		Ext.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT, function (choice) {
			if (choice === 'yes') {
				const vm = me.getViewModel();

				if (vm.get('tabMode') === BC.utils.BehaviorUtils.modes.create) {
					me.onClose();
				} else {
					vm.set('tabMode', BC.utils.BehaviorUtils.modes.view);
					me.onRefresh();
				}
			}
		});
	},

	onDelete: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		Ext.MessageBox.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (btn) {
			if (btn === 'yes') {
				const params = {};

				params.carModelSetId = vm.get('carModelSetDetail.carModelSetId');
				params.changeTimestamp = vm.get('carModelSetDetail.changeTimestamp');
				v.setLoading();

				BC.utils.RequestUtils
					.ajax({
						url: 'carmodel/deleteCarModelSet.json',
						params: BC.utils.RequestUtils.encodeRequestParams(params),
						tContext: vm.get('tContext')
					})
					.then(function (result) {
						if (result.success) {
							if (v.hasListener('datachanged')) {
								v.fireEvent('datachanged');
							}

							SDBP.MainTabPanel.remove(SDBP.MainTabPanel.getActiveTab());
						}
					}).always(v.setLoading.bind(v, false))
					.done();
			}
		});
	},

	onSave: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			tabMode = vm.get('tabMode');

		if (!v.down('form').isValid()) {
			BC.utils.MessageUtils.showFormIsInvalid();
			return;
		}

		v.setLoading(true);
		let params;
		if (tabMode === BC.utils.BehaviorUtils.modes.create) {
			params = BC.utils.RecordUtils.getByTOMetadata(vm.get('carModelSetDetail'), SDBP.modelGen.admin.car.NewCarModelSetITOModel.metadata);
		} else {
			params = BC.utils.RecordUtils.getByTOMetadata(vm.get('carModelSetDetail'), SDBP.modelGen.admin.car.ChangedCarModelSetITOModel.metadata);
		}

		// fix of params.carModelSetId when user used d&d
		if (params.carModelIdList.length && params.carModelIdList[0] === undefined) {
			const carModelList = v.down('bcMultiSelectorField[name=carModelList]').multiSelector.store.data.items;
			params.carModelIdList = BC.utils.RecordUtils.idsOf(carModelList);
			// for (let i = 0; i < carModelList.length; i++) {
			// 	params.carModelIdList.push(carModelList[i].carModelId);
			// }

		}

		BC.utils.RequestUtils
			.ajax({
				url: tabMode === BC.utils.BehaviorUtils.modes.create ? 'carmodel/createNewCarModelSet.json' : 'carmodel/modifyCarModelSet.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				const data = result.data;

				if (result.success) {
					if (v.hasListener('datachanged')) {
						v.fireEvent('datachanged');
					}
					if (tabMode === BC.utils.BehaviorUtils.modes.create) {
						vm.set('carModelSetId', data.id);
					}
					vm.set('tabMode', BC.utils.BehaviorUtils.modes.view);
					me.onRefresh();
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},
});