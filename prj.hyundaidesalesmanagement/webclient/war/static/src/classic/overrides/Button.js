/**
 *
 * @author vladislav.kostka
 * @since 24.01.2019
 */

Ext.define('HDSM.overrides.Button', {
	override: 'Ext.button.Button',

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
			this.addCls('formLine-button')
		}
		if (this.getMenu()) {
			this.getMenu().addCls('button-menu')
		}
		this.addCls('detailTab-action-button');
	},

	// afterRender: function() {
	// 	this.callParent(arguments);
	// 	if (this.getTabIndex() === -1)
	// 	this.setTabIndex(0);
	// },

	applyHighlight: function(highlight){
		if (highlight) {
		   this.setUI(this.getUI());
		}
	},

	applyFormLine: function(formLine){
		if (formLine) {
			this.addCls('formLine-button')
		}
	},

	getUI: function () {
		return 'detailTab-action-button';
	}
});