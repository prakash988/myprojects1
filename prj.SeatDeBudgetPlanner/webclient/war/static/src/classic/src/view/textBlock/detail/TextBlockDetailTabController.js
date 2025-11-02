/**
 * Text Block Detail Controller
 *
 * @author bretislav.kindl
 * @since 16.09.2022
 */
Ext.define('SDBP.view.textBlock.detail.TextBlockDetailTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.sdbpTextBlockDetailTabController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'SDBP.i18n',
		'SDBP.modelGen.admin.planning.monetary.ChangedTocTextBlockITOModel',
		'SDBP.modelGen.admin.planning.monetary.NewTocTextBlockITOModel'
	],

	onRefresh: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			tabMode = vm.get('tabMode');

		v.setLoading(true);
		let params = {};

		if (tabMode === BC.utils.BehaviorUtils.modes.view) {
			params.tocTextBlockId = vm.get('tocTextBlockId');
		} else if (!Ext.isEmpty(vm.get('sourceTocTextBlockId'))) {
			params.sourceTocTextBlockId = vm.get('sourceTocTextBlockId');
		}


		BC.utils.RequestUtils
			.ajax({
				url: tabMode === BC.utils.BehaviorUtils.modes.create
					? 'textBlock/readTocTextBlockDetailForNew.json'
					: 'textBlock/readTocTextBlockDetail.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/** @type { SDBP.admin.planning.monetary.TocTextBlockDetailOTO} */
				const tabData = result.data;

				if (result.success && tabData) {

					vm.set('textBlockData', tabData);

					//hardcoded permissionLevel for TocCategorySlaveTab to enable slaveTab
					vm.set('textBlockData.tocCategorySlaveTabPermissionLevel', BC.utils.BehaviorUtils.behaviors.ENABLED.name);
				}
			}).always(v.setLoading.bind(v, false))
			.done();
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
				let params = {};

				params.tocTextBlockId = vm.get('textBlockData.tocTextBlockId');
				params.changeTimestamp = vm.get('textBlockData.changeTimestamp');
				v.setLoading();

				BC.utils.RequestUtils
					.ajax({
						url: 'textBlock/deleteTocTextBlock.json',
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
			return;
		}

		v.setLoading(true);
		let params;
		if (tabMode === BC.utils.BehaviorUtils.modes.create) {
			params = BC.utils.RecordUtils.getByTOMetadata(vm.get('textBlockData'), SDBP.modelGen.admin.planning.monetary.NewTocTextBlockITOModel.metadata);
		} else {
			params = BC.utils.RecordUtils.getByTOMetadata(vm.get('textBlockData'), SDBP.modelGen.admin.planning.monetary.ChangedTocTextBlockITOModel.metadata);
		}

		// params.formattedText = me.lookupReference('htmlEditor').getValue();
		params.formattedText = vm.get('textBlockData.formattedText')

		if (Ext.isEmpty(params.formattedText)) {
			BC.utils.MessageUtils.showWarning(SDBP.i18n.text.view.textblock.detail.TextBlockDetailController.MSG_FORMATTED_TEXT_IS_REQUIRED);
			v.setLoading(false);
			return;
		}

		BC.utils.RequestUtils
			.ajax({
				url: (tabMode === BC.utils.BehaviorUtils.modes.create)
					? 'textBlock/createTocTextBlock.json'
					: 'textBlock/modifyTocTextBlock.json',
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
						vm.set('tocTextBlockId', data.id);
					}
					vm.set('tabMode', BC.utils.BehaviorUtils.modes.view);
					me.onRefresh();
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onBtnCopy: function () {
		const vm = this.getViewModel(),
			id = vm.get('textBlockData.tocTextBlockId');

		if (!Ext.isEmpty(id)) {
			SDBP.MainTabPanel.openTextBlockDetail(null, BC.utils.BehaviorUtils.modes.create, id);
		}
	},

	onBtnCreateNew: function () {
		SDBP.MainTabPanel.openTextBlockDetail(null, BC.utils.BehaviorUtils.modes.create);
	},

});