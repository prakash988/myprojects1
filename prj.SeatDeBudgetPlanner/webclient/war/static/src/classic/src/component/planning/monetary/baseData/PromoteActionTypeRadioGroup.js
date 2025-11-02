/**
 * Promote  ActionType RadioGroup
 *
 * @author Vivek.gn
 * @since 03-04-2020
 */
Ext.define('SDBP.component.planning.monetary.baseData.PromoteActionTypeRadioGroup', {
	extend: 'Ext.container.Container',
	alias: 'widget.sdbpPromoteActionTypeRadioGroup',

	requires: [
		'BC.component.form.DisplayField',
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'Ext.container.Container',
		'Ext.form.FieldContainer',
		'Ext.form.field.Radio',
		'SDBP.i18n'
	],

	config: {
		value: null,
		carReletadPromoteActionTypeGroupList: null,
		carUnreletadPromoteActionTypeGroupList: null,
		promoteActionTypeModeBehavior: null
	},

	updateCarReletadPromoteActionTypeGroupList: function () {
		this.loadRadioData();
	},

	updateCarUnreletadPromoteActionTypeGroupList: function () {
		this.loadRadioData();
	},

	publishes: ['value'],

	loadRadioData: function () {
		var me = this,
			carRelatedGroupList = me.getCarReletadPromoteActionTypeGroupList(),
			carUnrelatedGroupList = me.getCarUnreletadPromoteActionTypeGroupList();

		BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
				me.removeAll();

				if (!Ext.isEmpty(carRelatedGroupList)) {
					var carRelatedRadioContainer = Ext.create({
						xtype: 'fieldcontainer',
						fieldLabel: SDBP.i18n.text.promoteaction.field.label.TYPE,
						labelStyle: 'vertical-align: top; padding-top: 9px;',
						hidden: !Ext.isEmpty(carRelatedGroupList),
						bind: {
							modeBehavior: '{promoteActionTypeModeBehavior}'
						},
						defaults: {
							defaultBindProperty: null
						},
						margin: '0 0 0 0',
						columns: 1
					});

					me.add({
						xtype: 'bcDisplayField',
						fieldLabel: SDBP.i18n.text.promoteaction.field.label.CARRELATEDTYPES,
						hidden: !Ext.isEmpty(carRelatedGroupList),
						defaultBindProperty: null,
						bind: {
							modeBehavior: '{promoteActionTypeModeBehavior}'
						},
						labelWidth: '200',
						margin: '10 0 0 0'
					});

					for (var i = 0; i < carRelatedGroupList.length; i++) {
						carRelatedRadioContainer.add(me.addParentRadio(carRelatedGroupList[i]));
						for (var j = 0; j < carRelatedGroupList[i].promoteActionTypeList.length; j++) {
							carRelatedRadioContainer.add(me.addChildRadio(carRelatedGroupList[i].promoteActionTypeList[j], carRelatedGroupList[i].promoteActionGroupCode));
						}
					}

					this.add(carRelatedRadioContainer);
				}

				if (!Ext.isEmpty(carUnrelatedGroupList)) {
					var carUnRelatedRadioContainer = Ext.create({
						xtype: 'fieldcontainer',
						fieldLabel: SDBP.i18n.text.promoteaction.field.label.TYPE,
						labelStyle: 'vertical-align: top; padding-top: 9px;',
						bind: {
							modeBehavior: '{promoteActionTypeModeBehavior}'
						},
						defaults: {
							defaultBindProperty: null
						},
						margin: '0 0 0 0',
						columns: 1
					});

					me.add({
						xtype: 'bcDisplayField',
						fieldLabel: SDBP.i18n.text.promoteaction.field.label.CARUNRELATEDTYPES,
						bind: {
							modeBehavior: '{promoteActionTypeModeBehavior}'
						},
						defaultBindProperty: null,
						labelWidth: '200',
						margin: '10 0 0 0'
					});

					for (var i = 0; i < carUnrelatedGroupList.length; i++) {
						carUnRelatedRadioContainer.add(me.addParentRadio(carUnrelatedGroupList[i]));
						for (var j = 0; j < carUnrelatedGroupList[i].promoteActionTypeList.length; j++) {
							carUnRelatedRadioContainer.add(me.addChildRadio(carUnrelatedGroupList[i].promoteActionTypeList[j], carUnrelatedGroupList[i].promoteActionGroupCode));
						}
					}

					this.add(carUnRelatedRadioContainer);
				}
			},
			this
		);

		if (this.getValue()) {
			if (this.down('[inputValue=' + this.getValue() + ']')) {
				this.down('[inputValue=' + this.getValue() + ']').setValue(true);
			}
		}
	},

	addParentRadio: function (groupList) {
		return {
			xtype: 'radio',
			inputValue: groupList.promoteActionGroupCode,
			boxLabel: groupList.promoteActionGroupName,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll,
			name: 'parentRadios',
			margin: '10 0 0 0'
		}
	},

	addChildRadio: function (promoteActionTypeList, parentRadioName) {
		return {
			xtype: 'radio',
			inputValue: promoteActionTypeList.promoteActionTypeId,
			boxLabel: promoteActionTypeList.promoteActionTypeName,
			parentRadioName: parentRadioName,
			name: 'childRadios',
			bind: {
				modeBehavior: '{promoteActionTypeModeBehavior}'
			},
			margin: '10 0 0 20',
			listeners: {
				change: function (cmp, newValue, oldValue) {
					var me = this,
						radioGroupCmp = this.up('sdbpPromoteActionTypeRadioGroup')
					if (newValue === true) {
						radioGroupCmp.selectParentRadio(this);
						if (radioGroupCmp.getValue() !== cmp.inputValue) {
							radioGroupCmp.publishState('value', me.inputValue);
							if (this.getMode() === BC.utils.BehaviorUtils.modes.edit || this.getMode() === BC.utils.BehaviorUtils.modes.create) {
								this.lookupController().reloadSubTabVersionData(this);
							}
						}
					}
				}
			}
		}
	},

	selectParentRadio: function (val) {
		var parentRadioName = val.parentRadioName.replace(',', '\\,');

		this.down('[inputValue=' + parentRadioName + ']').setValue(true);
	},

	updateValue: function (val) {
		if (this.down('[inputValue=' + val + ']')) {
			this.down('[inputValue=' + val + ']').setValue(true)
		}
	}
});
