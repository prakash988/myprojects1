/**
 * Customer Payment Term List SubTabController
 *
 * @author bretislav.kindl
 * @since 24.03.2023
 */
Ext.define('PSAFS.view.customer.paymentTermList.CustomerPaymentTermListSubTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsCustomerPaymentTermListSubTabController',

	requires: [
		'BC.component.FormDialogWindow',
		'BC.component.form.DateField',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.DateUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermBrowseViewOTOModel',
		'PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermItemOTOModel',
		'PSAFS.modelGen.protocol.request.ProtocolRequestCarModelItemOTOModel',
		'PSAFS.view.customer.paymentTermList.dialog.CustomerPaymentTermDialog'
	],

	onRefresh: function () {
		const store = this.getStore('paymentDataGridStore');

		if (store) {
			store.reload();
		}
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onGridStoreResponseData: function (store, data) {
		const vm = this.getViewModel(),
			/** @type {PSAFS.customer.paymentterm.CustomerPaymentTermBrowseViewOTO} */
			d = data.data;

		vm.set(PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermBrowseViewOTOModel.metadata.customerPaymentTermCreationPermissionLevel.name, d.customerPaymentTermCreationPermissionLevel);
		vm.set(PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermBrowseViewOTOModel.metadata.customerPaymentTermCreationProblemList.name, d.customerPaymentTermCreationProblemList);
		vm.set('warningMsg', d.warningMessage);
		vm.set('customerVatIdentWarning', d.customerVatIdentWarning);
		let customerPaymentData = {
			customerVatIdent: d.customerVatIdent
		};
		vm.set('customerPaymentData', customerPaymentData);
	},

	onLeadTimeInDaysRenderer: function (value, metaData, record) {
		this.columnFieldDefaultMetadataRender(metaData, record);
		if (!Ext.isEmpty(value)) {
			return value + ' ' + PSAFS.i18n.text.customer.contract.CustomerContractSubTab.browseGrid.column.leadTimeInDays.renderer.DAYS
		}
		return ''
	},

	onStateRenderer: function (value, metaData, record) {
		const metadata = PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermItemOTOModel.metadata;
		if (record.get(metadata.customerVatIdentWarning.name)) {
			metaData.style += " color: red !important;"
		}
		if (record.get(metadata.state.name).id === PSAFS.EnumMetadata.customer.CustomerPaymentTermState.constants.ACTIVE.name) {
			metaData.style += " font-weight: bold;";
		}
		if (BC.utils.BehaviorUtils.isEnabled(record.get(metadata.customerPaymentTermReleasingPermissionLevel.name))) {
			metaData.tdCls = 'paymentTermReleasingCls';
			metaData.tdCls += ' bc-editable-cell';
			return value.text;
		} else if (record.get(metadata.state.name).id === PSAFS.EnumMetadata.customer.CustomerPaymentTermState.constants.RUNNING.name) {
			metaData.style += " color: #f7b72a;";
			return value.text;
		} else {
			return value.text;
		}
	},

	columnFieldDefaultMetadataRender: function (metaData, record) {
		const metadata = PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermItemOTOModel.metadata;
		if (record.get(metadata.state.name).id === PSAFS.EnumMetadata.customer.CustomerPaymentTermState.constants.ACTIVE.name) {
			metaData.style += " font-weight: bold;"
		}
		if (record.get(metadata.customerVatIdentWarning.name)) {
			metaData.style += " color: red !important;"
		}
	},

	onColumnRender: function (value, metaData, record) {
		this.columnFieldDefaultMetadataRender(metaData, record);
		return value;
	},

	onDateColumnRender: function (value, metaData, record) {
		this.columnFieldDefaultMetadataRender(metaData, record);
		return BC.utils.DateUtils.formatDate(value, BC.utils.DateUtils.formats.DATE_ONLY);
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onPaymentTermAdd: function (component, e) {
		const me = this,
			v = me.getView();
		let dlg = v.add({
			xtype: 'psafsCustomerPaymentTermDialog',
			viewModel: {
				data: {
					dialogMode: BC.utils.BehaviorUtils.modes.create
				}
			}
		});
		dlg.on('datachanged', me.onRefresh, me);
		dlg.show();
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onPaymentTermDetail: function (component, e) {
		const me = this,
			vm = me.getViewModel(),
			record = vm.get('paymentDataSelectedRecord');

		me.openGridItemDetailDialog(record.get(PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermItemOTOModel.metadata.customerPaymentTermId.name));
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onPaymentTermCancellation: function (component, e) {
		const me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			m = PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermItemOTOModel.metadata,
			selectedRecord = vm.get('paymentDataSelectedRecord');
		let params = {
			customerPaymentTermId: selectedRecord.get(m.customerPaymentTermId.name),
			changeTimestamp: selectedRecord.get(m.changeTimestamp.name)
		};

		Ext.MessageBox.confirm(BC.i18n.text.common.dlg.warning.TITLE,
			PSAFS.i18n.text.customer.contract.CustomerContractSubTab.cancelCustomerPaymentTerm.CONFIRMATION_MSG,
			function (btn) {
				if (btn === 'yes') {
					view.setLoading(true);
					BC.utils.RequestUtils
						.ajax({
							url: 'paymentTerm/cancelCustomerPaymentTerm.json',
							params: BC.utils.RequestUtils.encodeRequestParams(params),
							tContext: vm.get('tContext')
						})
						.then(function (result) {
							if (result.success) {
								me.onRefresh();
							}
						}).always(view.setLoading.bind(view, false))
						.done();
				}
			});
	},

	paymentTermTerminationDialog: function () {
		const me = this;

		return {
			xtype: 'bcFormDialogWindow',
			width: 600,
			title: PSAFS.i18n.text.customer.contract.CustomerContractSubTab.paymentTermTerminationDialog.TITLE,
			closable: false,
			constrain: true,
			modal: true,
			form: {
				margin: 0,
				padding: 0,
				markEditableFields: true,
				trackResetOnLoad: true,
				bbar: [
					'->',
					PSAFS.component.Button.createButtonOk({
						handler: me.onPaymentTermTerminationDialogOk,
						formBind: true
					}),
					PSAFS.component.Button.createButtonClose({
						handler: function (cmp) {
							cmp.up('bcFormDialogWindow').destroy();
						}
					})
				],
				layout: {
					type: 'vbox',
					//align: 'stretch'
				},
				items: [
					{
						xtype: 'box',
						html: PSAFS.i18n.text.customer.contract.CustomerContractSubTab.paymentTermTerminationDialog.TEXT,
						margin: '0 0 12 0'
					},
					{
						xtype: 'bcDateField',
						fieldLabel: PSAFS.i18n.text.customer.contract.CustomerContractSubTab.paymentTermTerminationDialog.DATEFIELD,
						metadata: PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermItemOTOModel.metadata.minimalTerminationDate,
						allowBlank: false,
						labelWidth: 160,
						bind: {
							minValue: '{paymentDataSelectedRecord.minimalTerminationDate}',
							maxValue: '{paymentDataSelectedRecord.validUntil}'
						}
					},
				]
			}
		}
	},

	onPaymentTermTerminationDialogOk: function (cmp) {
		const me = this,
			dlg = cmp.up('bcFormDialogWindow'),
			view = dlg.up('psafsCustomerPaymentTermListSubTab'),
			controller = view.lookupController(),
			vm = view.lookupViewModel(),
			m = PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermItemOTOModel.metadata,
			selectedRecord = vm.get('paymentDataSelectedRecord');
		let params = {
			customerPaymentTermId: selectedRecord.get(m.customerPaymentTermId.name),
			changeTimestamp: selectedRecord.get(m.changeTimestamp.name),
			terminationDate: dlg.down('bcDateField').getValue(),
		};
		view.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'paymentTerm/terminateCustomerPaymentTerm.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				if (result.success) {
					controller.onRefresh();
					dlg.destroy();
				}
			}).always(view.setLoading.bind(view, false))
			.done();
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onPaymentTermTermination: function (component, e) {
		const me = this,
			v = me.getView();
		let dlg = v.add(me.paymentTermTerminationDialog());
		dlg.show();
	},

	/**
	 * @param {Ext.view.View} component
	 * @param {Ext.data.Model} record
	 * @param {HTMLElement} item
	 * @param {Number} index
	 * @param {Ext.event.Event} e
	 */
	onGridItemClick: function (component, record, item, index, e) {
		const me = this;

		if (BC.utils.BehaviorUtils.isEnabled(record.get('customerPaymentTermViewingPermissionLevel'))) {
			me.openGridItemDetailDialog(record.get(PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermItemOTOModel.metadata.customerPaymentTermId.name));
		}
	},

	openGridItemDetailDialog: function (customerPaymentTermId) {
		const me = this,
			v = me.getView();
		let dlg = v.add({
			xtype: 'psafsCustomerPaymentTermDialog',
			viewModel: {
				data: {
					customerPaymentTermId: customerPaymentTermId,
					dialogMode: BC.utils.BehaviorUtils.modes.view
				}
			}
		});
		dlg.on('datachanged', me.onRefresh, me);
		dlg.show();
	},

	onBeforeCellEdit: function (plugin, cell) {
		const m = PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermItemOTOModel.metadata;
		if (cell.field === m.state.name) {
			if (BC.utils.BehaviorUtils.isEnabled(cell.record.get(m.customerPaymentTermReleasingPermissionLevel.name))) {
				this.releaseCustomerPaymentTerm(cell.record);
			}
		}
		return false;
	},

	releaseCustomerPaymentTerm: function (record) {
		const me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			m = PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermItemOTOModel.metadata;
		let params = {
			customerPaymentTermId: record.get(m.customerPaymentTermId.name),
			changeTimestamp: record.get(m.changeTimestamp.name)
		};
		Ext.MessageBox.confirm(BC.i18n.text.common.dlg.warning.TITLE,
			PSAFS.i18n.text.customer.contract.CustomerContractSubTab.releaseCustomerPaymentTerm.CONFIRMATION_MSG,
			function (btn) {
				if (btn === 'yes') {
					view.setLoading(true);
					BC.utils.RequestUtils
						.ajax({
							url: 'paymentTerm/releaseCustomerPaymentTerm.json',
							params: BC.utils.RequestUtils.encodeRequestParams(params),
							tContext: vm.get('tContext')
						})
						.then(function (result) {
							if (result.success) {
								me.onRefresh();
							}
						}).always(view.setLoading.bind(view, false))
						.done();
				}
			});
	},

	onCustomerPaymentTermApprovalListViewingClick: function (btn, event){
		const record = event.record;
		PSAFS.MainTabPanel.openPaymentTermApprovalBrowseTab(record.get(PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermItemOTOModel.metadata.customerPaymentTermApprovalId.name));
	}
})
;