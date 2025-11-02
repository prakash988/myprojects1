/**
 * Protocol Dealer Access Data Sub Tab Controller
 *
 * @author priyanka.khatawate
 * @since 06-10-2020
 */
Ext.define('PSAFS.view.protocol.detail.dealer.ProtocolDealerAccessDataSubTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsProtocolDealerAccessDataSubTabController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.dealer.ChangedProtocolDealerAccessDataITOModel',
		'PSAFS.modelGen.protocol.dealer.ProtocolDealerAccessDataOTOModel'
	],

	uses: [
		'BC.EnumMetadata',
		'BC.utils.DateUtils',
		'PSAFS.modelGen.protocol.dealer.ProtocolDealerAccessItemITOModel',
		'PSAFS.modelGen.protocol.dealer.ProtocolDealerAccessItemOTOModel',
		'PSAFS.view.protocol.ProtocolOpportunityDialog'
	],

	onRefresh: function () {
		const me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			params = {
				protocolId: vm.get('protocolId'),
				mandantContext: vm.get('mandantContext')
			};

		view.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'protocol/readProtocolDealerAccessData.json',
				params: params,
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/** @type{PSAFS.protocol.dealer.ProtocolDealerAccessDataOTO} data */
				const data = result.data;

				if (result.success && data) {

					vm.getStore('dealerAccessStore').setData(data.dealerList);
					vm.set('dealerAccessSubTabRecord', data);

					vm.set(PSAFS.modelGen.protocol.dealer.ProtocolDealerAccessDataOTOModel.metadata.protocolDealerAccessDataModificationPermissionLevel.name,
						data.protocolDealerAccessDataModificationPermissionLevel);
					me.insertItemsToRadioGroupFromList(data.availableProtocolDealerAccessType, data.protocolDealerAccessType);
					vm.notify();
					view.refreshMode();
				}
			}).always(view.setLoading.bind(view, false))
			.done();
	},

	/**
	 * @param {BC.LocalizedEnumOTO[]} list
	 * @param {BC.LocalizedEnumOTO|NULL} selected
	 */
	insertItemsToRadioGroupFromList: function (list, selected = null) {
		const items = [];
		this.lookupReference('dealerAccessRadioGroup').removeAll();
		list.forEach(function (record) {
			const item = {
				boxLabel: record.text,
				inputValue: record.id,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
			};
			if (selected != null && selected.id === record.id) {
				item.checked = true;
			}
			items.push(item);
		});
		this.lookupReference('dealerAccessRadioGroup').add(items);
		return items;
	},

	onEdit: function () {
		this.getViewModel().set('dealerAccessSubTabMode', BC.utils.BehaviorUtils.modes.edit);
	},

	onNewDealer: function () {
		const vm = this.getViewModel(),
			excludedDealerIdList = [],
			dealerAccessStore = this.getStore('dealerAccessStore');

		for (let i = 0; i < dealerAccessStore.getCount(); i++) {
			excludedDealerIdList.push(dealerAccessStore.getAt(i).get(PSAFS.modelGen.protocol.dealer.ProtocolDealerAccessItemOTOModel.metadata.dealerId.name));
		}
		vm.set('excludedDealerIdList', excludedDealerIdList);
		vm.set('dealerAccessDetailRecord', null);
		this.getView().getProtocolDealerAccessDialog().show();
	},

	onRemoveDealer: function () {
		const vm = this.getViewModel(),
			record = vm.get('dealerAccessGridSelection'),
			store = vm.getStore('dealerAccessStore');

		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (choice) {
			if (choice === 'yes') {
				store.remove(record);
				record.destroy();
				vm.set('dealerAccessGridSelection', null);
			}
		});
	},

	onDealerRemove: function (cmp) {
		const me = this,
			vm = this.getViewModel(),
			record = vm.get('dealerAccessGridSelection'),
			store = vm.getStore('dealerAccessStore'),
			m = PSAFS.modelGen.protocol.dealer.ProtocolDealerAccessItemOTOModel.metadata,
			dealerAccessRemovalPermissionLevel = record.get(m.dealerAccessRemovalPermissionLevel.name),
			dealerAccessDeactivationPermissionLevel = record.get(m.dealerAccessDeactivationPermissionLevel.name);

		if (dealerAccessRemovalPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (choice) {
				if (choice === 'yes') {
					store.remove(record);
					record.destroy();
					vm.set('dealerAccessGridSelection', null);
				}
			});
		} else if (dealerAccessDeactivationPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, PSAFS.i18n.text.protocolDealer.deactivate.MSG, function (choice) {
				if (choice === 'yes') {
					me.doDealerDeactivation(record);
				}
			});
		} else {
			cmp.setDisabled(true);
		}
	},

	/**
	 * @private
	 * @param record
	 */
	doDealerDeactivation: function (record) {
		const view = this.getView(),
			vm = this.getViewModel(),

			params = {
				protocolId: vm.get('protocolId'),
				dealerId: record.get(PSAFS.modelGen.protocol.dealer.ProtocolDealerAccessItemOTOModel.metadata.dealerId.name)
			};
		view.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'protocol/readProtocolDealerAccessItemForDeactivatedDealerAccess.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				if (result.success) {
					record.set(result.data);
				}
			})
			.always(() => {
				view.setLoading(false);
			})
			.done()
	},


	/**
	 * @returns {PSAFS.protocol.dealer.ChangedProtocolDealerAccessDataITO}
	 */
	createChangedProtocolDealerAccessDataITO: function () {
		const vm = this.getViewModel(),
			formData = this.getViewModel().get('dealerAccessSubTabRecord'),
			dealerAccessStore = vm.getStore('dealerAccessStore'),
			/** @type PSAFS.protocol.dealer.ChangedProtocolDealerAccessDataITO */
			ito = BC.utils.RecordUtils.getByTOMetadata(formData, PSAFS.modelGen.protocol.dealer.ChangedProtocolDealerAccessDataITOModel.metadata);

		ito.dealerList = [];

		dealerAccessStore.each(function (item) {
			const dealer = BC.utils.RecordUtils.getByTOMetadata(item, PSAFS.modelGen.protocol.dealer.ProtocolDealerAccessItemITOModel.metadata);
			dealer.validSince = (dealer.validSince) ? BC.utils.DateUtils.formatDate(dealer.validSince, BC.utils.DateUtils.formats.SERVER) : dealer.validSince;
			dealer.validUntil = (dealer.validUntil) ? BC.utils.DateUtils.formatDate(dealer.validUntil, BC.utils.DateUtils.formats.SERVER) : dealer.validUntil;
			ito.dealerList.push(dealer);
		});
		return ito;
	},

	onSave: function () {
		const params = this.createChangedProtocolDealerAccessDataITO();

		params['forceUpdate'] = false;

		if (this.getViewModel().get('dealerAccessSubTabRecord').opportunityData.opportunitySupported) {
			this.getOpportunityDialog().setCallback(function (opportunityId) {
				params.opportunityId = opportunityId;
				this.lookupController().doSave(params);
			})
			this.getOpportunityDialog().show();

		} else {
			params.opportunityId = null;
			this.doSave(params);
		}
	},

	getOpportunityDialog: function () {
		if (!this.$opportunityDialog) {
			this.$opportunityDialog = this.getView().add({
				xtype: 'psafsProtocolOpportunityDialog',
				opportunityData: this.getViewModel().get('dealerAccessSubTabRecord').opportunityData,
			});
		}
		return this.$opportunityDialog;
	},

	doSave: function (params) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			saveFn = function () {

				v.setLoading(true);
				BC.utils.RequestUtils
					.ajax({
						url: 'protocol/updateProtocolDealerAccessData.json',
						params: BC.utils.RequestUtils.encodeRequestParams(params),
						tContext: vm.get('tContext')
					})
					.then(function (result) {
						if (result.success) {
							if (!result.data.success && result.data.message) {
								BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, result.data.message.text,
									function (choice) {
										if (choice === 'yes') {
											params['forceUpdate'] = true;
											saveFn();
										}
									});
							} else {
								me.getViewModel().set('dealerAccessSubTabMode', BC.utils.BehaviorUtils.modes.view);
								v.fireEvent('dataChanged');
							}
						}
					}).always(v.setLoading.bind(v, false))
					.done()
			};

		if (params.protocolDealerAccessType === PSAFS.EnumMetadata.protocol.ProtocolDealerAccessType.constants.ACCESSIBLE_FOR_PARTICULAR_DEALERS.name && !params.dealerList.length) {
			BC.utils.MessageUtils.showWarning(PSAFS.i18n.text.customer.dealeraccess.alert.LISTEMPTY);
			return;
		}

		if (params.protocolDealerAccessType !== PSAFS.EnumMetadata.protocol.ProtocolDealerAccessType.constants.ACCESSIBLE_FOR_PARTICULAR_DEALERS.name && params.dealerList && params.dealerList.length) {
			BC.Msg.confirm(
				BC.i18n.text.common.dlg.confirm.TITLE, PSAFS.i18n.text.customer.dealeraccess.confirm.LISTWILLBECLEARED,
				function (choice) {
					if (choice === 'yes') {
						params.dealerList = [];
						saveFn();
					}
				}
			);
			return;
		}

		saveFn();
	},

	onEditCancel: function () {
		const me = this,
			vm = this.getViewModel();

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
			function (choice) {
				if (choice === 'yes') {
					vm.set('dealerAccessSubTabMode', BC.utils.BehaviorUtils.modes.view);
					me.onRefresh();
				}
			}, {
				mandantContext: vm.get('mandantContext')
			});
	},

	onDialogOk: function () {
		const view = this.getView(),
			vm = this.getViewModel(),
			dealerAccessStore = vm.getStore('dealerAccessStore'),
			params = {
				dealerId: vm.get('dealerAccessDetailRecord.dealerName.id'),
				protocolId: vm.get('protocolId')
			};

		view.getProtocolDealerAccessDialog().hide();
		view.setLoading();
		BC.utils.RequestUtils
			.ajax({
				url: 'protocol/readProtocolDealerAccessItemForNewDealerAccess.json',
				params: params,
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				if (result.success) {
					if (dealerAccessStore.findExact('dealerId', result.data.dealerId) === -1) {
						dealerAccessStore.add(result.data);
					}
				}
			}).always(view.setLoading.bind(view, false))
			.done()
	},

	onCancel: function () {
		const me = this;

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
			function (choice) {
				if (choice === 'yes') {
					me.getView().getProtocolDealerAccessDialog().hide();
				}
			}, {
				mandantContext: me.getViewModel().get('mandantContext')
			}
		);
	},

	validDateRenderer: function (value, metaData) {
		metaData.tdCls += ' bc-editable-cell';
		if (metaData.record.get('defaultValidityPeriod') === false) {
			return '<i><u>' + BC.utils.DateUtils.formatDate(value, metaData.column.format) + '</u></i>'
		} else {
			return BC.utils.DateUtils.formatDate(value, metaData.column.format);
		}

	},

	onBeforeCellEdit: function (plugin, cell) {
		if (this.getViewModel().get('dealerAccessSubTabMode') === BC.utils.BehaviorUtils.modes.view) {
			return false;
		}

		const m = PSAFS.modelGen.protocol.dealer.ProtocolDealerAccessItemOTOModel.metadata;

		if (cell.field === m.validSince.name) {
			cell.column.getEditor().setMinValue(cell.record.get(m.minimalValidSince.name));
			cell.column.getEditor().setMaxValue(cell.record.get(m.validUntil.name));
		} else if (cell.field === m.validUntil.name) {
			cell.column.getEditor().setMinValue(cell.record.get(m.validSince.name));
			cell.column.getEditor().setMaxValue(cell.record.get(m.maximalValidUntil.name));
		}
	},

	onCellEdit: function (plugin, cell) {
		if (cell.value == null) {
			return;
		}

		const m = PSAFS.modelGen.protocol.dealer.ProtocolDealerAccessItemOTOModel.metadata;

		if (cell.field === m.validSince.name) {
			this.getProtocolDealerItemForModifiedDealer(cell.record, cell.value, cell.record.get(m.validUntil.name));
		} else if (cell.field === m.validUntil.name) {
			this.getProtocolDealerItemForModifiedDealer(cell.record, cell.record.get(m.validSince.name), cell.value);
		}
	},

	getProtocolDealerItemForModifiedDealer: function (record, validSince, validUntil) {
		const view = this.getView(),
			vm = this.getViewModel(),
			selectedRecord = vm.get('selectedRecord'),
			params = {
				protocolId: vm.get('protocolId'),
				dealerId: record.get('dealerId'),
				validSince: BC.utils.DateUtils.formatDate(validSince, BC.utils.DateUtils.formats.SERVER),
				validUntil: BC.utils.DateUtils.formatDate(validUntil, BC.utils.DateUtils.formats.SERVER)
			};

		view.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'protocol/readProtocolDealerAccessItemForModifiedDealerAccess.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				if (result.success) {
					record.set(result.data);
				}
			})
			.always(() => {
				view.setLoading(false);
			})
			.done()
	}

});