/**
 * Promote Action Condition
 *
 * @author vivek.gn
 * @since 8/13/2019
 */
Ext.define('SDBP.component.planning.monetary.baseData.PromoteActionCondition', {
	extend: 'Ext.container.Container',
	alias: 'widget.sdbpPromoteActionCondition',
	requires: [
		'BC.EnumMetadata',
		'BC.component.Button',
		'BC.component.multiselector.MultiSelector',
		'BC.data.Store',
		'BC.modelGen.KeyValueOTOModel',
		'BC.utils.BehaviorUtils',
		'Ext.container.Container',
		'Ext.layout.container.Fit',
		'Ext.layout.container.VBox',
		'SDBP.component.CheckBox'
	],

	config: {
		/**
		 * @cfg {String} label
		 * Label of multiselect component
		 */
		label: null,

		/**
		 * @cfg {SDBP.planning.monetary.action.PromoteActionConditionOTO} value
		 * Defines the data in multiselect component (assignmentType, conditionActive, conditionItemList)
		 */
		value: null,

		/**
		 * @cfg {Object} extraParams
		 * Defines the additional parameters required for multiselect store to get data (planningYear, volumeBasisVersion)
		 *
		 */
		extraParams: null,

		/**
		 * @cfg {Object} conditionSearch
		 * xtype of Multiselector search component
		 *
		 */
		conditionSearch: null,

		/**
		 * @cfg {String} fieldName
		 * Multiselector field name
		 *
		 */
		fieldName: BC.modelGen.KeyValueOTOModel.metadata.text.name,

		/**
		 * @cfg {Object} componentsBehaviors
		 * Behaviors of checkbox and multiselector search button
		 *
		 */
		componentsBehaviors: null,

		/**
		 * @cfg {Object} externalActionConditionLabel
		 * External action condition label
		 *
		 */
		externalActionConditionLabel: null,
	},

	isFormField: true,

	layout: {
		type: 'vbox',
		align: 'stretch'
	},
	publishes: ['value'],
	listeners: {
		afterSetMode: function() {
			if(this.getComponentsBehaviors()) {
				this.updateComponentsBehaviors(this.getComponentsBehaviors());
			}
		}
	},
	initComponent: function () {
		var me = this;
		me.items = [
			{
				xtype: 'sdbpCheckBox',
				margin: '15 0 0 15',
				name: me.id + 'checkBox',
				boxLabel: me.label,
				defaultBindProperty: null,
				listeners: {
					change: function (checkbox, newValue, oldValue) {
						var promoteActionCondition = checkbox.up('sdbpPromoteActionCondition'),
							promoteActionConditionValue = promoteActionCondition.getValue(),
							multiSelectCmp = promoteActionCondition.down('bcMultiSelector'),
							multiSelectButtonCmp = multiSelectCmp.down('bcButton'),
							storeDataCount = multiSelectCmp.getStore().getCount();

						promoteActionCondition.validate();
						multiSelectCmp.body.applyStyles((storeDataCount === 0 && newValue)
							? { 'border-color': '#ff0000' }
							: { 'border-color': '#d0d0d0' });
						promoteActionConditionValue.conditionActive = newValue;
						promoteActionCondition.publishState('value', promoteActionConditionValue);
						multiSelectButtonCmp.setBehavior(newValue === true
							? BC.utils.BehaviorUtils.behaviors.ENABLED
							: BC.utils.BehaviorUtils.behaviors.HIDDEN);
					}
				}
			},
			me.externalActionConditionLabel,
			{
				xtype: 'container',
				width: 300,
				height: 250,
				layout: 'fit',
				items: [
					{
						xtype: 'bcMultiSelector',
						fieldName: me.fieldName,
						margin: '15 15 15 15',
						minHeight: 24,
						cls: 'multiselector',
						selectToolConfig: BC.component.Button.createButtonChoose({
							//behavior: BC.utils.BehaviorUtils.behaviors.DISABLED,
							behavior: BC.utils.BehaviorUtils.behaviors.HIDDEN,
							hidden: true,
							handler: function () {
								var searchPopup = this.searchPopup;

								if (searchPopup) {
									searchPopup.getStore().load();
								}
								this.onShowSearch.call(this);
								if(searchPopup) {
									searchPopup.hideDockedItemsOnFocus();
								}
							}
						}),
						search: me.conditionSearch,
						store: {
							type: 'bcStore',
							model: BC.modelGen.KeyValueOTOModel,
							tContext: '{tContext}'
						},
						listeners: {
							afterrender: function () {
								this.getStore().on('datachanged', function (store) {
									var arr = [],
										promoteActionCondition = this.up('sdbpPromoteActionCondition'),
										promoteActionConditionValue = promoteActionCondition.getValue();
									store.each(function (rec) {
										arr.push(rec.data)
									});
									promoteActionConditionValue.conditionItemList = arr;
									promoteActionCondition.publishState('value', promoteActionConditionValue);
									if (arr.length === 0 && this.down('bcButton').isDisabled() === false && promoteActionConditionValue.conditionActive === true) {
										this.removeBodyCls('x-panel-default-outer-border-rbl');
										this.removeBodyCls('x-noborder-t');
										this.body.applyStyles({ 'border-color': '#ff0000' });
									} else {
										this.addBodyCls('x-panel-default-outer-border-rbl');
										this.addBodyCls('x-noborder-t');
										this.body.applyStyles({ 'border-color': '#d0d0d0' });
									}
								}, this);

							}
						}
					}
				]
			}
		];
		me.callParent(arguments);
	},

	/**
	 * @param {SDBP.planning.monetary.action.PromoteActionConditionOTO} val
	 * @returns {SDBP.planning.monetary.action.PromoteActionConditionOTO}
	 */
	applyValue: function (val) {
		if (!val) {
			val = {};
			val.conditionActive = false;
			val.conditionItemList = [];
		}
		return val;
	},

	updateValue: function (val) {
		this.down('sdbpCheckBox').setValue(val.conditionActive);
		this.down('bcMultiSelector').getStore().loadRawData(val.conditionItemList);
		this.down('sdbpCheckBox').setAllowBlank(!val.mandatory);
		if(val.mandatory === true && val.conditionModificationPermissionLevel !== BC.EnumMetadata.permissionLevel.constants.HIDDEN.name) {
			this.down('sdbpCheckBox').setValue(val.mandatory);
		}
		this.validate();
	},

	setExtraParams: function (val) {
		if (this.down('bcMultiSelector').searchPopup) {
			this.down('bcMultiSelector').searchPopup.setExtraParams(val);
		} else {
			this.down('bcMultiSelector').getSearch().extraParams = val;
		}
	},

	updateComponentsBehaviors: function (val) {
		this.down('sdbpCheckBox').setBehavior(val.checkBoxBehavior);
		let buttonBehavior = (val.multiselectorBehavior === BC.utils.BehaviorUtils.behaviors.DISABLED) ? BC.utils.BehaviorUtils.behaviors.HIDDEN : val.multiselectorBehavior;
		this.down('bcMultiSelector').down('bcButton').setBehavior(buttonBehavior);
		this.setHidden(val.conditionHidden);
	},

	isValid: function () {
		var checkBoxCmp = this.down('sdbpCheckBox');

		if (checkBoxCmp.getAllowBlank() === false && checkBoxCmp.getValue() === false) {
			return false;
		} else {
			return true;
		}
	},

	isDirty: function(){
		return false;
	},

	/**
	 * @link Ext.form.field.Field#validate
	 */
	validate: function () {
		var checkBoxCmp = this.down('sdbpCheckBox');

		if(this.getHidden() === true) {
			return true;
		} else {
			if (checkBoxCmp.getAllowBlank() === false && checkBoxCmp.getValue() === false) {
				return false;
			} else {
				return true;
			}
		}
	}
});