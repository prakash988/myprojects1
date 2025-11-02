/**
 *  Override of BC.component.form.ComboBox with implemantation of UI changing based on user or mandant context
 *
 *  Unfortunately Ext does not define UI for combobox picker so it is necessary to set Css class instead
 *
 * @author adam.dressler
 * @since 22.11.2017
 */
Ext.define('PSAFS.overrides.ComboBox', {
	override: 'BC.component.form.ComboBox',

	requires: [
		'PSAFS.utils.MandantUtils'
	],

	config: {
		highlight: true
	},

	initComponent: function () {
		this.callParent(arguments);
		this.getHighlight();
		this.addCls(this.getComboBoxUI());

		if (this.getHighlight()){
			this.addListener('expand', this.setPickerStyle)
		}
	},

	setPickerStyle: function () {
		var UI = this.getPickerUI();

		if (!this.hasMandantCls){
			this.hasMandantCls = true;
			this.getPicker().removeCls(UI);
			this.getPicker().addCls(UI);
		}
	},

	getComboBoxUI: function(){
		var mandantContext = this.lookupViewModel().get('mandantContext');
		mandantContext = mandantContext || BC.userContext;

		return PSAFS.utils.MandantUtils.getMandantUI('combobox-', mandantContext);
	},

	getPickerUI: function(){
		var mandantContext = this.lookupViewModel().get('mandantContext');
		mandantContext = mandantContext || BC.userContext;

		return PSAFS.utils.MandantUtils.getMandantUI('combobox-picker-', mandantContext);
	}

});