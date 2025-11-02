/**
 * PromoCodeGroupBrowseTab Controller
 *
 * @author priyanka.khatawate
 * @since 31-08-2020
 */
Ext.define('PSAFS.view.protocol.promoCode.PromoCodeGroupBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsPromoCodeGroupBrowseTabController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.RecordUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.promocode.ChangedPromoCodeGroupITOModel',
		'PSAFS.modelGen.protocol.promocode.NewPromoCodeGroupITOModel',
		'PSAFS.modelGen.protocol.promocode.PromoCodeGroupBrowseViewOTOModel'
	],

	onGridStoreResponseData: function (store, data) {

		const vm = this.getViewModel(),
			/** @type {PSAFS.protocol.promocode.PromoCodeGroupBrowseViewOTO} */
			d = data.data;
		vm.set(
			PSAFS.modelGen.protocol.promocode.PromoCodeGroupBrowseViewOTOModel.metadata.promoCodeGroupCreationPermissionLevel.name,
			d.promoCodeGroupCreationPermissionLevel
		);
		vm.set(
			PSAFS.modelGen.protocol.promocode.PromoCodeGroupBrowseViewOTOModel.metadata.promoCodeGroupListExportPermissionLevel.name,
			d.promoCodeGroupListExportPermissionLevel
		);
	},

	onRefresh: function () {
		const vm = this.getViewModel();

		if (vm.getStore('gridStore')) {
			vm.getStore('gridStore').reload();
		}
	},

	onOpenDetail: function () {
		const me = this,
			vm = me.getViewModel(),
			dlg = me.getView().getPromoCodeGroupDetailDialog(),
			selectedRecord = vm.get('selectedRecord');

		if (selectedRecord) {
			const selection = selectedRecord.data;
			if (selection) {
				me.loadDetail(selection.promoCodeGroupId, BC.utils.BehaviorUtils.modes.view);
			}
		}
		dlg.show();
	},

	onOpenNew: function () {
		this.loadDetail(null, BC.utils.BehaviorUtils.modes.create);
	},

	onEdit: function () {
		const modeLabel = BC.i18n.text.common.btn.edit.LABEL,
			dlg = this.getView().getPromoCodeGroupDetailDialog();

		this.getViewModel().set('dialogMode', BC.utils.BehaviorUtils.modes.edit);
		dlg.setTitle(PSAFS.i18n.text.PROMO_CODE_GROUP + " - " + modeLabel);
	},

	loadDetail: function (promoCodeGroupId, mode) {
		const me = this,
			vm = me.getViewModel(),
			dlg = me.getView().getPromoCodeGroupDetailDialog(),
			url = 'promoCode/readPromoCodeGroupDetail.json',
			modeLabel = mode === BC.utils.BehaviorUtils.modes.edit
				? BC.i18n.text.common.btn.edit.LABEL
				: mode === BC.utils.BehaviorUtils.modes.create
					? BC.i18n.text.common.btn.neu.LABEL
					: BC.i18n.text.common.btn.details.LABEL,
			params = {
				promoCodeGroupId: promoCodeGroupId
			};

		dlg.setTitle(PSAFS.i18n.text.PROMO_CODE_GROUP + " - " + modeLabel);
		dlg.show();
		dlg.setLoading(true);

		vm.set('dialogMode', mode);
		if (mode === BC.utils.BehaviorUtils.modes.create) {
			vm.set('dialogData', { active: true });
			vm.notify();
			dlg.setLoading(false);
		} else {

			BC.utils.RequestUtils
				.ajax({
					url: url,
					tContext: vm.get('tContext'),
					params: BC.utils.RequestUtils.encodeRequestParams(params),
					context: {
						mandantContext: vm.get('mandantContext')
					}
				})
				.then(function (result) {
					/**
					 * @type {PSAFS.protocol.promocode.PromoCodeGroupDetailOTO} data
					 */
					const data = result.data;
					if (result.success && data) {
						vm.set('dialogData', data);
						vm.notify();
					}

				}).always(dlg.setLoading.bind(dlg, false))
				.done();
		}

	},

	onSave: function () {
		const me = this,
			vm = this.getViewModel(),
			dialogData = vm.get('dialogData'),
			dlgMode = vm.get('dialogMode'),
			dlg = this.getView().getPromoCodeGroupDetailDialog();
		let params, url;

		dlg.setLoading(true);


		if (dlgMode === BC.utils.BehaviorUtils.modes.create) {
			url = 'promoCode/createPromoCodeGroup.json';
			params = BC.utils.RecordUtils.getByTOMetadata(dialogData, PSAFS.modelGen.protocol.promocode.NewPromoCodeGroupITOModel.metadata);
		} else {
			url = 'promoCode/updatePromoCodeGroup.json';
			params = BC.utils.RecordUtils.getByTOMetadata(dialogData, PSAFS.modelGen.protocol.promocode.ChangedPromoCodeGroupITOModel.metadata);
		}

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				method: 'POST',
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				if (result.success) {
					if (dlgMode === BC.utils.BehaviorUtils.modes.edit) {
						me.loadDetail(dialogData.promoCodeGroupId, BC.utils.BehaviorUtils.modes.view);
						me.onRefresh();
					} else {
						me.loadDetail(result.data.id, BC.utils.BehaviorUtils.modes.view);
						me.onRefresh();
					}
				}

				dlg.setLoading(false);
			})
			.done();
	},


	onDelete: function () {
		const me = this,
			vm = me.getViewModel(),
			/** @type {PSAFS.protocol.promocode.PromoCodeGroupDetailOTO} data */
			dialogData = vm.get('dialogData'),
			dlg = me.getView().getPromoCodeGroupDetailDialog();

		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (button) {
			if (button === 'yes') {
				dlg.setLoading();

				BC.utils.RequestUtils
					.ajax({
						url: 'promoCode/deletePromoCodeGroup.json',
						params: {
							promoCodeGroupId: dialogData.promoCodeGroupId,
							changeTimeStamp: dialogData.changeTimestamp
						},
						context: {
							mandantContext: vm.get('mandantContext')
						}
					})
					.then(function (result) {
						if (result.success) {
							me.onCloseDialog();
							me.onRefresh();
						}
					}).always(dlg.setLoading.bind(dlg, false))
					.done();
			}
		});
	},

	onCloseDialog: function () {
		this.getView().getPromoCodeGroupDetailDialog().hide();
	},

	onCancel: function () {
		const me = this,
			vm = me.getViewModel(),
			dialogMode = vm.get('dialogMode');

		if (dialogMode === BC.utils.BehaviorUtils.modes.edit) {
			BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
				function (choice) {
					if (choice === 'yes') {
						vm.set('dialogMode', BC.utils.BehaviorUtils.modes.view);
						me.onOpenDetail();
					}
				}
			);

		} else {
			me.onCloseDialog();
		}
	}
});
