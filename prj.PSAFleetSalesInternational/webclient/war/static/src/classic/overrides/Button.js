/**
 * Override of BC.component.form.ComboBox which allows to set style for picker while using BC comboBox
 *
 * @author adam.dressler
 * @since 22.11.2017
 */

Ext.define('PSAFS.overrides.Button', {
	override: 'Ext.button.Button',

	config: {
		/**
		 * @cfg {Boolean} formLine - if true, button will be smaller to fit line in form and it will not break form layout
		 */
		formLine: null
	},

	initComponent: function () {
		this.callParent(arguments);
		if (this.getFormLine()) {
			this.addCls('formLine-button-psa')
		}

		if (this.getMenu()) {
			this.getMenu().addCls('button-menu-psa')
		}
	}
});