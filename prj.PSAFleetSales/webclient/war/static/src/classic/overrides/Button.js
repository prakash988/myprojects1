/**
 * Override of BC.component.form.ComboBox which allows to set style for picker while using BC comboBox
 *
 * @author adam.dressler
 * @since 22.11.2017
 */

Ext.define('PSAFS.overrides.Button', {
	override: 'Ext.button.Button',

	requires: [
		'PSAFS.utils.MandantUtils'
	],

	config: {

		/**
		 * @cfg {Boolean} highlight - if true, button will be in mandant color
		 */
		highlight: null,

		/**
		 * @cfg {Boolean} formLine - if true, button will be smaller to fit line in form and it will not break form layout
		 */
		formLine: null
	},

	initComponent: function () {
		this.callParent(arguments);
		if (this.getFormLine()) {
			this.addCls(PSAFS.utils.MandantUtils.getMandantUI('formLine-button-', BC.userContext))
		}

		if (this.getMenu()) {
			this.getMenu().addCls(PSAFS.utils.MandantUtils.getMandantUI('button-menu-', BC.userContext))
		}
	},

	applyHighlight: function(highlight){
		if (highlight) {
			this.setUI(this.getMandantUI());
		}
	},

	applyFormLine: function(formLine){
		if (formLine) {
			this.addCls(PSAFS.utils.MandantUtils.getMandantUI('formLine-button-', BC.userContext))
		}
	},

	getMandantUI: function () {
		var mandantContext = this.lookupViewModel() ? this.lookupViewModel().get('mandantContext') : BC.userContext;
		mandantContext = mandantContext || BC.userContext;

		return PSAFS.utils.MandantUtils.getMandantUI('detailTab-action-button-', mandantContext);
	}
});