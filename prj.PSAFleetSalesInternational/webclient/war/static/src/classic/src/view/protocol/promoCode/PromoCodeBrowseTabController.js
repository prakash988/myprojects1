/**
 * Promo Code Browse Tab Controller
 *
 * @author Vivek.gn
 * @since 15-09-2020
 */
Ext.define('PSAFS.view.protocol.promoCode.PromoCodeBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsPromoCodeBrowseTabController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.promocode.ChangedPromoCodeITOModel',
		'PSAFS.modelGen.protocol.promocode.NewPromoCodeITOModel',
		'PSAFS.modelGen.protocol.promocode.PromoCodeBrowseViewOTOModel'
	],

	onGridStoreResponseData: function (store, data) {
		const vm = this.getViewModel(),
			/** @type {PSAFS.protocol.promocode.PromoCodeBrowseViewOTO} */
			d = data.data;

		vm.set(
			PSAFS.modelGen.protocol.promocode.PromoCodeBrowseViewOTOModel.metadata.promoCodeListExportPermissionLevel.name,
			d.promoCodeListExportPermissionLevel
		);
		vm.set(PSAFS.modelGen.protocol.promocode.PromoCodeBrowseViewOTOModel.metadata.promoCodeCreationPermissionLevel.name, d.promoCodeCreationPermissionLevel);
	},

	onRefresh: function () {
		const store = this.getViewModel().getStore('gridStore');

		if (store) {
			store.reload();
		}
	},

	onPromoCodeDetailClick: function () {
		const me = this,
			vm = me.getViewModel(),
			promoCodeId = vm.get('selectedPromoCodeRecord').getData().promoCodeId;

		me.loadPromoCodeDetailData(promoCodeId, BC.utils.BehaviorUtils.modes.view);
	},

	onCreatePromoCode: function () {
		this.loadPromoCodeDetailData(null, BC.utils.BehaviorUtils.modes.create);
	},

	loadPromoCodeDetailData: function (promoCodeId, mode) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			dlg = v.getPromoCodeDetailDialog();
		let params,
			url;

		dlg.show();
		dlg.setLoading(true);

		if (mode === BC.utils.BehaviorUtils.modes.create) {
			url = 'promoCode/readPromoCodeDetailForNew.json';
			params = null;
		} else {
			url = 'promoCode/readPromoCodeDetailData.json';
			params = {
				promoCodeId: promoCodeId
			};
		}

		vm.set('detailDialogMode', mode);
		vm.set('modeTitle', ' - ' + BC.utils.BehaviorUtils.getModeLabel(mode));

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: params,
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				/**
				 * @type{PSAFS.protocol.promocode.PromoCodeDetailOTO}
				 */
				var data = result.data;

				vm.set('promoCodeDetailData', data);
				vm.set('promoCodeId', data.promoCodeId)
				vm.notify();
			}).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	onPromoCodeDelete: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			dlg = v.getPromoCodeDetailDialog();

		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT,
			function (choice) {
				if (choice === 'yes') {
					dlg.setLoading();
					BC.utils.RequestUtils
						.ajax({
							url: 'promoCode/deletePromoCode.json',
							params: {
								promoCodeId: vm.get('promoCodeDetailData').promoCodeId,
								changeTimestamp: vm.get('promoCodeDetailData').changeTimestamp
							},
							context: {
								mandantContext: vm.get('mandantContext')
							}
						})
						.then(function (result) {
							if (result.success) {
								me.onRefresh();
								dlg.hide();
							}
						}).always(dlg.setLoading.bind(dlg, false))
						.done();
				}
			}
		);
	},

	onPromoCodeDetailDialogClose: function () {
		var me = this,
			v = me.getView(),
			dlg = v.getPromoCodeDetailDialog();

		dlg.form.reset();
		dlg.hide();
	},

	onPromoCodeEditClick: function () {
		var me = this,
			vm = me.getViewModel();

		vm.set('detailDialogMode', BC.utils.BehaviorUtils.modes.edit);
	},

	onPromoCodeCancel: function () {
		var me = this,
			vm = me.getViewModel();

		me.loadPromoCodeDetailData(vm.get('promoCodeId'), BC.utils.BehaviorUtils.modes.view);
	},

	onPromoCodeSave: function () {
		var me = this,
			vm = me.getViewModel(),
			mode = vm.get('detailDialogMode');

		if (mode === BC.utils.BehaviorUtils.modes.create) {
			me.saveNewPromoCode();
		} else {
			me.modifyPromoCode();
		}
	},

	saveNewPromoCode: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			dlg = v.getPromoCodeDetailDialog();
		vm.notify();
		if (!dlg.getForm().isValid()) {
			return;
		}
		const promoCodeDetailData = vm.get('promoCodeDetailData'),
			itoMetadata = PSAFS.modelGen.protocol.promocode.NewPromoCodeITOModel.metadata,
			params = BC.utils.RecordUtils.getByTOMetadata(promoCodeDetailData, itoMetadata);

		dlg.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'promoCode/createPromoCode.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success) {
					me.loadPromoCodeDetailData(result.data.id, BC.utils.BehaviorUtils.modes.view);
					me.onRefresh();
					BC.utils.MessageUtils.showWarning(PSAFS.i18n.text.protocol.promoCode.PromoCodeBrowseTabController.newPromo.warning.MSG);
				}
			}).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	modifyPromoCode: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			dlg = v.getPromoCodeDetailDialog();
		vm.notify();
		if (!dlg.getForm().isValid()) {
			return;
		}
		var promoCodeDetailData = vm.get('promoCodeDetailData'),
			itoMetadata = PSAFS.modelGen.protocol.promocode.ChangedPromoCodeITOModel.metadata,
			params = BC.utils.RecordUtils.getByTOMetadata(promoCodeDetailData, itoMetadata);

		if (vm.get('subSubChannelListChangeFlag')) {
			Ext.MessageBox.confirm(BC.i18n.text.common.dlg.warning.TITLE,
				PSAFS.i18n.text.protocol.promoCode.PromoCodeDetailDialog.confirmmsg.TEXT, function (btn) {
					if (btn === 'yes') {
						me.executeModification(params);
					}
				});
		} else {
			me.executeModification(params);
		}
	},

	validatePromoCodeAttributes: function (cmp) {
		const me = this,
			v = me.getView(),
			vm = this.getViewModel();

		if (!(cmp.hasFocus || (cmp.picker && cmp.picker.hasFocus))) {
			return;
		}

		vm.notify();


		const params = {
			marketId: BC.utils.RecordUtils.idOf(vm.get('promoCodeDetailData.market')),
			mandantId: BC.utils.RecordUtils.idOf(vm.get('promoCodeDetailData.mandant')),
			promoCodeId: vm.get('promoCodeDetailData.promoCodeId'),
			promoCode: vm.get('promoCodeDetailData.promoCode'),
			validSince: vm.get('promoCodeDetailData.validSince'),
			validUntil: vm.get('promoCodeDetailData.validUntil'),
			subSubChannelIdList: BC.utils.RecordUtils.idsOf(vm.get('promoCodeDetailData.subSubChannelList'))
		};

		//check mandatory fields
		if (!params.marketId || !params.mandantId) {
			return;
		}

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'promoCode/validatePromoCodeAttributes.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				if (result.success) {
					/** @type {PSAFS.protocol.promocode.PromoCodeValidationResultOTO} */
					const data = result.data;
					let promoCodeDetailData = vm.get('promoCodeDetailData');
					Ext.apply(promoCodeDetailData, data);
					vm.set('promoCodeDetailData', promoCodeDetailData);
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	executeModification: function (params) {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			dlg = v.getPromoCodeDetailDialog();

		dlg.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'promoCode/modifyPromoCode.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success) {
					me.loadPromoCodeDetailData(vm.get('promoCodeId'), BC.utils.BehaviorUtils.modes.view);
					me.onRefresh();
				}
			}).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	/**
	 * @param {Ext.form.field.Field} component
	 * @param {Object} newValue
	 * @param {Object} oldValue
	 */
	onMarketSelect: function (component, newValue, oldValue) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		if (oldValue != null && !vm.get('detailDialogMode') !== BC.utils.BehaviorUtils.modes.view) {
			v.lookupReference('mandantCombo').clearValue();
		}
		me.validatePromoCodeAttributes(component);
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onHistory: function (component, e) {
		this.getView().getPromoCodeDetailDialog().getHistoryDialog().show();
		this.getStore('historyStore').reload();
	},

	onSubSubChannelListChange: function (cmp, newValue) {
		const me = this,
			vm = me.getViewModel();
		if (!vm.get('subSubChannelListChangeFlag')) {
			vm.set('subSubChannelListChangeFlag', true);
		}
		vm.set('promoCodeDetailData.subSubChannelList', newValue);
		me.validatePromoCodeAttributes(cmp);
	}

});