/**
 * Customer Contract SpecialBonus FieldSet
 * - binds store and renders list of checkboxes
 *
 * @author petr.darbujan
 * @since 20.06.2018
 */
Ext.define('PSAFS.view.customer.contract.CustomerContractSpecialBonusFieldSet', {
	extend: 'Ext.form.FieldSet',
	alias: 'widget.psafsCustomerContractSpecialBonusFieldSet',

	mixins: ['Ext.util.StoreHolder'],

	requires: [
		'Ext.layout.container.Table'
	],

	uses: [
		'BC.component.form.CheckBox',
		'BC.component.form.DisplayField',
		'BC.utils.BehaviorUtils',
		'Ext.container.Container',
		'Ext.layout.container.VBox',
		'PSAFS.modelGen.customer.contract.CustomerContractSpecialBonusOTOModel'
	],

	layout: {
		type: 'table',
		column: 3
	},

	/**
	 * @inheritDoc {@link Ext.util.StoreHolder#getStoreListeners}
	 * @return {Object}
	 */
	getStoreListeners: function () {
		var me = this;
		return {
			//beforeload: this.onStoreBeforeLoad,
			//add: me.onStoreAdd,
			//datachanged: me.onStoreAdd,
			loadlocalData: me.onStoreLoad,
			scope: me
		}
	},

	/**
	 * @param {Ext.data.Store} store
	 * @param {PSAFS.customer.contract.CustomerContractSpecialBonusOTO[]/PSAFS.customer.contract.CustomerContractSpecialBonusOTO[]} records
	 */
	onStoreLoad: function (store, records) {

		//BC.utils.CommonUtils.doWithSuspendedLayouts(function () {

		this.removeAll();

		if (Ext.isEmpty(store.getCount())) {
			return;
		}

		for (var i = 0; i < store.getCount(); i++) {
			this.add(this.getRecordComponent(store.getAt(i), i));
		}

		//}, this);
	},

	/**
	 * @param {Ext.data.Store} store
	 * @param {PSAFS.customer.contract.CustomerContractSpecialBonusOTO[]/PSAFS.customer.contract.CustomerContractSpecialBonusOTO[]} records
	 */
	onStoreAdd: function (store, records) {

		//BC.utils.CommonUtils.doWithSuspendedLayouts(function () {

		this.removeAll();

		if (Ext.isEmpty(records)) {
			return;
		}

		for (var i = 0; i < records.length; i++) {
			this.add(this.getRecordComponent(records[i], i));
		}

		//}, this);
	},

	/**
	 *
	 * @param {PSAFS.modelGen.customer.contract.CustomerContractSpecialBonusOTOModel} record
	 * @param {number} position - record position (index) in the store
	 * @return {Object}
	 */
	getRecordComponent: function (record, position) {
		var me = this,
			m = PSAFS.modelGen.customer.contract.CustomerContractSpecialBonusOTOModel.metadata;
		var r = {
			xtype: 'container',
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			width: 240,
			items: [
				{
					xtype: 'bcCheckBox',
					boxLabel: record.get(m.text.name),
					checked: record.get(m.used.name),
					modeBehavior: BC.utils.BehaviorUtils.isEnabled(record.get(m.customerContractSpecialBonusModificationPermissionLevel.name))
						? BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
						: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll,
					disabled: true,
					tooltip: record.get(m.text.name),
					defaultBindProperty: null,
					recordId: record.getId(),
					listeners: {
						change: function (checkBox, newValue) {
							if (checkBox.hasFocus) {
								var r = me.getStore().getById(checkBox.recordId);
								checkBox.rendered = true;

								if (r) {
									r.set(m.used.name, newValue);
								}
							}
						}
					},
					height: 50
				},
				{
					xtype: 'bcDisplayField',
					value: record.get(m.additionalInfo.name),
					tooltip: record.get(m.additionalInfo.name),
					defaultBindProperty: null
				}
			]
		};

		if (position > 0) {
			r.margin = '0 0 0 12';
		}

		return r;
	}

});