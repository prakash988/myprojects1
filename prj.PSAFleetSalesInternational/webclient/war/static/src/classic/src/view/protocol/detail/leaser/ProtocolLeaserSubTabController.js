/**
 * Protocol Leaser Sub Tab Controller
 *
 * @author priyanka.khatawate
 * @since 12-10-2020
 */
Ext.define('PSAFS.view.protocol.detail.leaser.ProtocolLeaserSubTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsProtocolLeaserSubTabController',

	requires: [
		'BC.EnumMetadata',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.DateUtils',
		'BC.utils.RecordUtils',
		'BC.utils.MessageUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.leaser.ChangedProtocolLeaserDataITOModel',
		'PSAFS.modelGen.protocol.leaser.ProtocolLeaserItemOTOModel'
	],

	onRefresh: function () {
		const me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			params = { protocolId: vm.get('protocolId') };

		view.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'protocol/readProtocolLeaserData.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/** @type{PSAFS.protocol.leaser.ProtocolLeaserDataOTO} data */
				const data = result.data;

				if (result.success && data) {
					vm.getStore('leaserStore').setData(data.leaserList);
					vm.set('protocolLeaserData', data);

					vm.set('leasersCount', data.leaserList.length);
				}
			}).always(view.setLoading.bind(view, false))
			.done();
	},


	onEdit: function () {
		this.getViewModel().set('subTabMode', BC.utils.BehaviorUtils.modes.edit);
	},

	onEditCancel: function () {
		const me = this,
			vm = this.getViewModel();

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
			function (choice) {
				if (choice === 'yes') {
					vm.set('subTabMode', BC.utils.BehaviorUtils.modes.view);
					me.onRefresh();
				}
			}, {
				mandantContext: vm.get('mandantContext')
			});
	},

	/**
	 * @returns {PSAFS.protocol.leaser.ChangedProtocolLeaserDataITO}
	 */
	createChangedProtocolLeaserDataITO: function () {
		const vm = this.getViewModel(),
			protocolLeaserData = this.getViewModel().get('protocolLeaserData'),
			leaserStore = vm.getStore('leaserStore'),
			/** @type PSAFS.protocol.leaser.ChangedProtocolLeaserDataITO */
			r = BC.utils.RecordUtils.getByTOMetadata(protocolLeaserData, PSAFS.modelGen.protocol.leaser.ChangedProtocolLeaserDataITOModel.metadata);

		r.leaserList = [];

		leaserStore.each(function (item) {
			const validSince = item.get('validSince'),
				validUntil = item.get('validUntil');
			r.leaserList.push({
				leaserId: item.get('leaserId'),
				validSince: validSince ? BC.utils.DateUtils.formatDate(validSince, BC.utils.DateUtils.formats.SERVER) : validSince,
				validUntil: validUntil ? BC.utils.DateUtils.formatDate(validUntil, BC.utils.DateUtils.formats.SERVER) : validUntil
			});
		});

		return r;
	},

	onSave: function () {
		const params = this.createChangedProtocolLeaserDataITO();

		params['forceUpdate'] = false;
		this.doSave(params);
	},

	/**
	 * @param {PSAFS.protocol.leaser.ChangedProtocolLeaserDataITO} params
	 */
	doSave: function (params) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		//TODO problem with saving terminated leaser items
		v.setLoading();
		BC.utils.RequestUtils
			.ajax({
				url: 'protocol/updateProtocolLeaserData.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				if (result.success) {
					/** @type {PSAFS.common.ModificationResultOTO} */
					const data = result.data;
					if (data.success) {
						if (data.message) {
							BC.utils.MessageUtils.showWarning(data.message.text);
						}
						v.fireEvent('dataChanged');
						me.getViewModel().set('subTabMode', BC.utils.BehaviorUtils.modes.view);
					} else if (data.message) {
						BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, data.message.text,
							function (choice) {
								if (choice === 'yes') {
									params['forceUpdate'] = true;
									me.doSave(params);
								}
							});
					}
				}
			}).always(v.setLoading.bind(v, false))
			.done()
	},

	onNewLeaser: function () {
		const vm = this.getViewModel(),
			store = vm.getStore('leaserStore'),
			excludedCustomerIds = [];

		store.each(function (record) {
			excludedCustomerIds.push(record.getId());
		});

		vm.set('excludedCustomerIds', excludedCustomerIds);
		vm.set('protocolLeaserRecord', null);
		vm.notify();
		this.getView().getProtocolLeaserDialog().show();
	},

	onLeaserRemove: function (cmp) {
		const me = this,
			vm = this.getViewModel(),
			record = vm.get('selectedRecord'),
			store = vm.getStore('leaserStore'),
			leaserRemovalPermissionLevel = record.data.leaserRemovalPermissionLevel,
			leaserDeactivationPermissionLevel = record.data.leaserDeactivationPermissionLevel;

		if (leaserRemovalPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (choice) {
				if (choice === 'yes') {
					store.remove(record);
					record.destroy();
					vm.set('selectedRecord', null);
					vm.set('leasersCount', store.count());
					if (store.count() === 0) {
						vm.set('protocolLeaserData.leaserMandatory', false);
					}
				}
			});
		} else if (leaserDeactivationPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, PSAFS.i18n.text.protocolLeaser.deactivate.MSG, function (choice) {
				if (choice === 'yes') {
					vm.set('protocolLeaserDeactivationRecord', null);
					me.onLeaserDeactivation();
				}
			});
		} else {
			cmp.setDisabled(true);
		}
	},

	onAddLeaser: function () {
		const view = this.getView(),
			vm = this.getViewModel(),
			leaserStore = vm.getStore('leaserStore'),
			params = {
				protocolId: vm.get('protocolId'),
				leaserId: vm.get('leaser.id'),
				mandantContext: vm.get('mandantContext')
			};

		vm.set('leaser', null)
		view.setLoading();
		BC.utils.RequestUtils
			.ajax({
				url: 'protocol/readProtocolLeaserForNew.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				const data = result.data;
				if (result.success) {
					if (leaserStore.findExact('leaserId', result.data.leaserId) === -1) {
						leaserStore.add(data);
					}
					vm.set('leasersCount', leaserStore.count());
				}
			})
			.always(() => {
				view.getProtocolLeaserDialog().hide();
				view.setLoading(false);
			})
			.done();
	},

	onCancel: function () {
		this.getView().getProtocolLeaserDialog().hide();
	},

	onLeaserDeactivation: function () {
		const view = this.getView(),
			vm = this.getViewModel(),
			selectedRecord = vm.get('selectedRecord'),
			params = {
				protocolId: vm.get('protocolId'),
				leaserId: vm.get('selectedRecord').getId()
			};
		view.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'protocol/readProtocolLeaserItemForDeactivatedLeaser.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				if (result.success) {
					selectedRecord.set(result.data);
				}
			})
			.always(() => {
				view.setLoading(false);
			})
			.done()
	},

	onBeforeCellEdit: function (plugin, cell) {
		if (this.getViewModel().get('subTabMode') === BC.utils.BehaviorUtils.modes.view) {
			return false;
		}
		if (cell.field === PSAFS.modelGen.protocol.leaser.ProtocolLeaserItemOTOModel.metadata.validSince.name) {
			cell.column.getEditor().setMinValue(cell.record.get('minimalValidSince'));
			cell.column.getEditor().setMaxValue(cell.record.get("validUntil"));
		} else if (cell.field === PSAFS.modelGen.protocol.leaser.ProtocolLeaserItemOTOModel.metadata.validUntil.name) {
			cell.column.getEditor().setMinValue(cell.record.get('validSince'));
			cell.column.getEditor().setMaxValue(cell.record.get("maximalValidUntil"));
		}
	},

	getProtocolLeaserItemForModifiedLeaser(validSince, validUntil) {
		const view = this.getView(),
			vm = this.getViewModel(),
			selectedRecord = vm.get('selectedRecord'),
			params = {
				protocolId: vm.get('protocolId'),
				leaserId: vm.get('selectedRecord').getId(),
				validSince: BC.utils.DateUtils.formatDate(validSince, BC.utils.DateUtils.formats.SERVER),
				validUntil: BC.utils.DateUtils.formatDate(validUntil, BC.utils.DateUtils.formats.SERVER)
			};

		view.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'protocol/readProtocolLeaserItemForModifiedLeaser.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				if (result.success) {
					selectedRecord.set(result.data);
				}
			})
			.always(() => {
				view.setLoading(false);
			})
			.done()
	},

	onCellEdit: function (plugin, cell) {
		if (cell.value == null) {
			return;
		}
		if (cell.field === PSAFS.modelGen.protocol.leaser.ProtocolLeaserItemOTOModel.metadata.validSince.name) {
			this.getProtocolLeaserItemForModifiedLeaser(cell.value, cell.record.get("validUntil"));
		} else if (cell.field === PSAFS.modelGen.protocol.leaser.ProtocolLeaserItemOTOModel.metadata.validUntil.name) {
			this.getProtocolLeaserItemForModifiedLeaser(cell.record.get("validSince"), cell.value);
		}
	},

	onCellRenderer: function (value, metaData) {
		metaData.tdCls += ' bc-editable-cell';
		if (metaData.record.get('defaultValidityPeriod') === false) {
			return '<i><u>' + BC.utils.DateUtils.formatDate(value, metaData.column.format) + '</u></i>'
		} else {
			return BC.utils.DateUtils.formatDate(value, metaData.column.format);
		}

	}
});