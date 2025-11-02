/**
 * Car Model detail Controller
 *
 * @author ilja.meleskevic
 * @since 17/07/2023
 */
Ext.define('SDBP.view.carModel.detail.CarModelDetailController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.sdbpCarModelDetailController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'Ext.dom.Query',
		'SDBP.modelGen.admin.car.ChangedCarModelITOModel',
		'SDBP.modelGen.admin.car.NewCarModelITOModel'
	],
	onRefresh: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			tabMode = vm.get('tabMode'),
			url = (tabMode === BC.utils.BehaviorUtils.modes.create)
				? 'carmodel/readCarModelDetailForNew.json'
				: 'carmodel/readCarModelDetail.json';

		v.setLoading(true);
		const params = {};

		if (tabMode === BC.utils.BehaviorUtils.modes.view) {
			params.carModelId = vm.get('carModelId');
		} else if (!Ext.isEmpty(vm.get('sourceCarModelId'))) {
			params.sourceCarModelId = vm.get('sourceCarModelId');
		}

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				/** @type {SDBP.admin.car.CarModelDetailOTO} carModelDetail */
				const carModelDetail = result.data;

				if (result.success) {
					vm.set('carModelDetail', carModelDetail);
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

				params.carModelId = vm.get('carModelDetail.carModelId');
				params.changeTimestamp = vm.get('carModelDetail.changeTimestamp');
				v.setLoading();

				BC.utils.RequestUtils
					.ajax({
						url: 'carmodel/deleteCarModel.json',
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
			params = BC.utils.RecordUtils.getByTOMetadata(vm.get('carModelDetail'), SDBP.modelGen.admin.car.NewCarModelITOModel.metadata);
		} else {
			params = BC.utils.RecordUtils.getByTOMetadata(vm.get('carModelDetail'), SDBP.modelGen.admin.car.ChangedCarModelITOModel.metadata);
		}

		BC.utils.RequestUtils
			.ajax({
				url: tabMode === BC.utils.BehaviorUtils.modes.create ? 'carmodel/createNewCarModel.json' : 'carmodel/modifyCarModel.json',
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
						vm.set('carModelId', data.id);
					}
					vm.set('tabMode', BC.utils.BehaviorUtils.modes.view);
					me.onRefresh();
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onBtnCreateNew: function () {
		SDBP.MainTabPanel.openCarModelDetail(null, BC.utils.BehaviorUtils.modes.create);
	}
});