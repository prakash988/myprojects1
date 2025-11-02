/**
 * Request For Discount Browse Tab Controller
 *
 * @author priyanka.khatawate
 * @since 12-01-2021
 */
Ext.define('PSAFS.component.grid.protocol.RequestForDiscountBrowseTabController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsRequestForDiscountBrowseTabController',

	requires: [
		'BC.component.form.KeyValueCombo',
		'BC.utils.LinkUtils',
		'Ext.container.Container',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.request.ProtocolRequestItemOTOModel'
	],

	onRefresh: function () {
		const vm = this.getViewModel(),
			store = this.getStore('gridStore');
		if (vm.get('firstLoadFlag')) {
			vm.set('firstLoadFlag', false);
		}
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
			/** @type {PSAFS.protocol.request.ProtocolRequestBrowseViewOTO} */
			d = data.data;

		vm.set('selectedResponsibleUser', d.responsibleUser);
	},

	/**
	 *
	 * @param {String} value - dealer's number
	 * @param {Object} metaData
	 * @param {PSAFS.modelGen.protocol.request.ProtocolRequestItemOTOModel} record
	 * @returns {String}
	 */
	dealerNumberLinkRenderer: function (value, metaData, record) {
		return BC.utils.LinkUtils.generateLink(value, function () {
			PSAFS.MainTabPanel.openDealerDetailTab(record.get(PSAFS.modelGen.protocol.request.ProtocolRequestItemOTOModel.metadata.dealerId.name));
		});
	},

	/**
	 *
	 * @param {String} value - customer code number
	 * @param {Object} metaData
	 * @param {PSAFS.modelGen.protocol.request.ProtocolRequestItemOTOModel} record
	 * @returns {String}
	 */
	customerCodeLinkRenderer: function (value, metaData, record) {
		return BC.utils.LinkUtils.generateLink(value, function () {
			PSAFS.MainTabPanel.openCustomerDetailTab(record.get(PSAFS.modelGen.protocol.request.ProtocolRequestItemOTOModel.metadata.customerId.name));
		});
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onBtnDetail: function (component, e) {
		/** @type {PSAFS.modelGen.protocol.request.ProtocolRequestItemOTOModel} */
		const selectedRecord = this.getViewModel().get('selectedRecord')

		PSAFS.MainTabPanel.openProtocolRequestDetailTab(
			selectedRecord.get(PSAFS.modelGen.protocol.request.ProtocolRequestItemOTOModel.metadata.protocolId.name),
			selectedRecord.getId()
		);
	},

	onResponsibleUserChange: function (field, newValue) {
		const me = this,
			vm = me.getViewModel();
		if (field.hasFocus || (field.picker && field.picker.hasFocus)) {
			if (newValue === null && vm.get('responsibleUserId') && Ext.isEmpty(field.lastMutatedValue)) {
				vm.set('responsibleUserId', null);
				vm.notify();
				me.onRefresh();
			}
		}
	},

	onResponsibleUserSelect: function (field, record) {
		const me = this,
			vm = me.getViewModel();
		if (field.hasFocus || (field.picker && field.picker.hasFocus)) {
			if (Ext.isObject(record)) {
				vm.set('responsibleUserId', record.getId());
			} else {
				vm.set('responsibleUserId', null);
			}
			vm.notify();
			me.onRefresh();
		}
	},

	onResponsibleUserComboRender: function (cmp) {
		const me = this,
			vm = me.getViewModel();
		cmp.select(vm.get('responsibleUserId'));
	},

	onGridRender: function (cmp) {
		if (this.getView().up('[isSlaveTab]')) {
			return;
		}
		let tt = cmp.getDockedItems('toolbar[dock="top"]');

		let menuItems = ['-',
			{
				xtype: 'container', //PDA: Container is here to prevent the toolBar to add "default button UI" to the comboBox (the combobox will be without its trigger)
				items: [
					{
						xtype: 'bcKeyValueCombo',
						fieldLabel: PSAFS.i18n.text.component.grid.protocol.RequestForDiscountBrowseTabController.RESPONSIBLEUSER,
						forceSelection: true,
						searchSupport: true,
						queryCaching: false,
						queryParam: 'query',
						minChars: 2,
						width: 300,
						listConfig: {
							minWidth: 250
						},
						fieldStyle: {
							backgroundColor: 'white'
						},
						bind: {
							store: '{responsibleUserStore}',
							selection: '{selectedResponsibleUser}'
						},
						listeners: {
							change: 'onResponsibleUserChange',
							render: 'onResponsibleUserComboRender',
							select: 'onResponsibleUserSelect',
						}
					}
				]
			}

		];
		if (tt.length > 0) {
			// Insert last before the `fill`...
			// In case there is no `fill` the index is `-1`. This means the insert method will insert the items last.
			var i = tt[0].items.findIndexBy(function (item) {
				return item.isFill;
			});
			tt[0].insert(i, menuItems);
		}
	},
	onLeadTimeInDaysRenderer: function (value, metaData, record) {
		if (!Ext.isEmpty(value)) {
			return value + ' ' + PSAFS.i18n.text.request.browse.grid.column.paymentTermLeadTimeInDays.renderer.DAYS
		}
		return ''
	},

	/**
	 *
	 * @param {String} value - customer code number
	 * @param {Object} metaData
	 * @param {PSAFS.modelGen.protocol.request.ProtocolRequestItemOTOModel} record
	 * @returns {String}
	 */
	protocolCodeRenderer: function (value, metaData, record) {
		return BC.utils.LinkUtils.generateLink(value, function () {
			PSAFS.MainTabPanel.openProtocolDetailTab(record.get(PSAFS.modelGen.protocol.request.ProtocolRequestItemOTOModel.metadata.protocolId.name));
		});
	},
});