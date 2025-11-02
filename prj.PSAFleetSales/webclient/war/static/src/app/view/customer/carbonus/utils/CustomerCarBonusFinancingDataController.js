/**
 * CustomerCarBonus FinancingData Controller
 *
 * @author petr.darbujan
 * @since 27.12.2018
 */
Ext.define('PSAFS.view.customer.carbonus.utils.CustomerCarBonusFinancingDataController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsCustomerCarBonusFinancingDataController',

	/**
	 * @event bankproductnumberchanged
	 * Fired when the bankProductNumber is changed by user
	 */

	onRefresh: function () {
	},

	/**
	 * @param {Ext.form.field.Field} component
	 * @param {Object} newValue
	 */
	onFirstRadioGroupChange: function (component, newValue) {
		var vm = this.getViewModel(),
			hasFocus = false,
			radios = component.query('[isRadio]'),
			i = radios && radios.length || 0;

		while (i--) {
			if (radios[i].hasFocus === true) {
				hasFocus = true;
				break;
			}
		}

		if (newValue === 'yes') {
			vm.set('financingType', PSAFS.EnumMetadata.car.CarBonusApplicationFinancingType.constants.BANK_PRODUCT.name);
			vm.set('financingData.financingType.id', PSAFS.EnumMetadata.car.CarBonusApplicationFinancingType.constants.BANK_PRODUCT.name);
			vm.set('financingData.financingProvider', null);
			this.getViewModel().set('secondRadioGroupContainerHidden', true);
			this.cleanSecondRadioGroup();
			this.getView().publishState('financingData', this.getViewModel().get('financingData'));
		} else {
			this.getViewModel().set('secondRadioGroupContainerHidden', vm.get('financingData.financingType.id') === PSAFS.EnumMetadata.car.CarBonusApplicationFinancingType.constants.NONE.name || false);

			if (hasFocus) {
				vm.set('financingType', 'none');
				this.onRadioGroupValidityChange(this.lookupReference('secondRadioGroup'), false);
			} else {
				vm.set('financingType', vm.get('financingData.financingType.id'));
			}
		}


	},

	/**
	 * @param {Ext.form.field.Field} component
	 * @param {Object} newValue
	 */
	onSecondRadioGroupChange: function (component, newValue) {
		var vm = this.getViewModel();

		if (newValue === PSAFS.EnumMetadata.car.CarBonusApplicationFinancingType.constants.FINANCING_PROVIDER.name) {
			vm.set('financingType', PSAFS.EnumMetadata.car.CarBonusApplicationFinancingType.constants.FINANCING_PROVIDER.name);
			vm.set('financingData.financingType.id', PSAFS.EnumMetadata.car.CarBonusApplicationFinancingType.constants.FINANCING_PROVIDER.name);
			vm.set('financingData.bankProductNumber', null);
			this.getView().publishState('financingData', this.getViewModel().get('financingData'));
			this.onRadioGroupValidityChange(component, true);
			vm.notify();
			this.lookupReference('financingProvider').validate();
		}
		if (newValue === PSAFS.EnumMetadata.car.CarBonusApplicationFinancingType.constants.OTHER.name) {
			vm.set('financingType', PSAFS.EnumMetadata.car.CarBonusApplicationFinancingType.constants.OTHER.name);
			this.getViewModel().set('financingData.financingType.id', PSAFS.EnumMetadata.car.CarBonusApplicationFinancingType.constants.OTHER.name);
			vm.set('financingData.bankProductNumber', null);
			vm.set('financingData.financingProvider', null);
			this.getView().publishState('financingData', this.getViewModel().get('financingData'));
			this.onRadioGroupValidityChange(component, true);
		}
		component.isValid();
	},

	cleanSecondRadioGroup: function () {
		var secondRadioGroup = this.lookupReference('secondRadioGroup');
		secondRadioGroup.setValue('none');

	},

	/**
	 * @param {Ext.form.field.Field} component
	 * @param {Boolean} isValid
	 */
	onRadioGroupValidityChange: function (component, isValid) {

		var radios = component.query('[isRadio]'),
			i = radios && radios.length || 0;

		while (i--) {
			(isValid)
				? radios[i].removeCls('radio-invalid')
				: radios[i].addCls('radio-invalid');

		}
	},

	/**
	 * @param {Ext.form.field.Text} component
	 * @param {Object} newValue
	 * @param {Object} oldValue
	 */
	onBankProductNumberChange: function (component, newValue, oldValue) {
		if (newValue !== oldValue) {
			component.isChanged = true;
		}
	},

	/**
	 * @param {Ext.form.field.Text} component
	 */
	onBankProductNumberBlur: function (component) {
		if (component.isChanged === true) {
			this.getView().fireEvent('bankproductnumberchanged', component.getValue());
			component.isChanged = false;
		}
	},

	onBeforeSwitchChange: function (mode) {
		if (mode !== 'view') {
			this.lookupReference('firstRG').allowBlank = false;
			this.lookupReference('firstRG').validate();
			this.lookupReference('secondRadioGroup').allowBlank = false;
			this.lookupReference('secondRadioGroup').validate();
		}
	}

});