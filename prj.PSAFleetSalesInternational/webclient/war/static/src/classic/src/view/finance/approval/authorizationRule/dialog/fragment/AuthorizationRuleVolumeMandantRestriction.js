/**
 * Authorization Rule Integer Restrictions
 *
 * @author petr.darbujan
 * @since 11.07.2022
 */
Ext.define('PSAFS.view.finance.approval.authorizationRule.dialog.fragment.AuthorizationRuleVolumeMandantRestriction', {
	extend: 'Ext.container.Container',
	alias: 'widget.psafsAuthorizationRuleVolumeMandantRestriction',

	requires: [
		'BC.component.form.KeyValueCombo',
		'BC.component.form.NumberField',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'Ext.form.field.Checkbox',
		'Ext.layout.container.Table',
		'PSAFS.view.finance.approval.authorizationRule.dialog.fragment.AuthorizationRuleOverlappingWarning'
	],

	uses: [
		'BC.utils.RecordUtils',
		'PSAFS.modelGen.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleVolumeMandantRestrictionITOModel'  //PDA it must be here - validation
	],

	title: null,

	subTitle: null,

	/**
	 * @property {String} listType: 'commercialCarMandantRestrictionList' or 'passengerCarMandantRestrictionList'
	 */
	listType: null,

	config: {
		/**@type {PSAFS.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleVolumeMandantRestrictionOTO[]}*/
		value: null,

		/**
		 * @cfg {BC.store.KeyValueStore} supportedOperatorListStore
		 */
		supportedOperatorListStore: null
	},

	layout: {
		type: 'table',
		columns: 4
	},

	/**
	 *
	 * @param {PSAFS.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleVolumeMandantRestrictionOTO[]} value
	 */
	updateValue: function (value) {
		this.checkListType();
		if (!value) {
			return;
		}
		this.removeAll();

		this.add({ xtype: 'box', html: '<strong>' + this.title + ':</strong>' });
		this.add({ xtype: 'box', html: '<strong>' + this.subTitle + ':</strong>', colspan: 3 });
		let val, fieldWidth = 120, disabled = this.lookupController().getView().getMode() === 'view';
		for (let i = 0; i < value.length; i++) {
			val = value[i];
			let checkBox = this.add({
				xtype: 'checkbox',
				boxLabel: val.mandantName,
				value: val.restrictionActive,
				inputValue: val.mandantId,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				listeners: {
					change: function (checkBox, value) {
						if (checkBox.disabled) {
							return;
						}
						checkBox.operatorField.setDisabled(!value);
						checkBox.numberField.setDisabled(!value);
						checkBox.overlappingWarningField.hide();

						if (value) {
							checkBox.operatorField.setValue(checkBox.operatorField.defaultOperator);
							(checkBox.operatorField.store.count() > 1)
								? checkBox.operatorField.focus()
								: checkBox.numberField.focus();
						} else {
							checkBox.operatorField.setValue(null);
							checkBox.numberField.setValue(null);
						}
					}
				},
				defaultBindProperty: null,
				disabled: disabled,
				width: fieldWidth
			});
			checkBox.operatorField = this.add({
				xtype: 'bcKeyValueCombo',
				checkBox: checkBox,
				store: {
					type: 'bcKeyValueStore',
					proxy: {
						type: 'memory'
					},
					data: val.availableOperatorList
				},
				value: (val.restrictionActive)
					? val.operator
					: null,
				defaultOperator: val.operator,
				allowBlank: false,
				modeBehavior: (val.restrictionActive)
					? BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
					: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll,
				defaultBindProperty: null,
				disabled: disabled || !val.restrictionActive,
				width: fieldWidth,
				listeners: {
					select: function (combo, selection) {
						if (combo.disabled) {
							return;
						}
						if (selection) {
							combo.checkBox.overlappingWarningField.hide();
						}
					}
				}
			});
			checkBox.numberField = this.add({
				xtype: 'bcNumberField',
				checkBox: checkBox,
				value: val.value,
				allowBlank: false,
				modeBehavior: (val.restrictionActive)
					? BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
					: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll,
				defaultBindProperty: null,
				disabled: disabled || !val.restrictionActive,
				width: fieldWidth,
				listeners: {
					change: function (field, value) {
						if (field.disabled) {
							return;
						}
						if (value) {
							field.checkBox.overlappingWarningField.hide();
						}
					}
				}

			});
			checkBox.overlappingWarningField = this.add({
				xtype: 'psafsAuthorizationRuleOverlappingWarning',
				fieldIdent: val.fieldIdent
			});
		}
	},

	// updateSupportedOperatorList: function(list){
	//
	// }

	/**
	 * @return {PSAFS.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleVolumeMandantRestrictionITO[]}
	 */
	getRestrictionITO: function () {
		const checkboxes = this.query('checkbox'), r = [];
		let checkBox;
		for (let i = 0; i < checkboxes.length; i++) {
			checkBox = checkboxes[i];
			if (checkBox.checked) {
				r.push({
					mandantId: checkBox.inputValue,
					operator: BC.utils.RecordUtils.idOf(checkBox.operatorField.value),
					value: checkBox.numberField.getValue()
				});
			}
		}
		return r;
	},


	checkListType: function () {
		if (this.listType === null || this.listType === 'commercialCarMandantRestrictionList' || this.listType === 'passengerCarMandantRestrictionList') {
			return true;
		}
		throw this.getClassName() + ': Unsupported listType: ' + this.listType;
	}

});