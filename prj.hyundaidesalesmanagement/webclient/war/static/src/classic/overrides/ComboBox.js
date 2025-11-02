/**
 *  Override of BC.component.form.ComboBox
 *
 *
 * @author vladislav.kostka
 * @since 08.02.2019
 */
Ext.define('HDSM.overrides.ComboBox', {
	override: 'BC.component.form.ComboBox',

	config: {
		highlight: true
	},

	initComponent: function () {
		this.callParent(arguments);
		this.getHighlight();
		this.addCls(this.getComboBoxUI());
		this.setUI(this.getComboBoxUI());
	},

	getComboBoxUI: function(){
		return 'combobox-hyundai';
	},
});