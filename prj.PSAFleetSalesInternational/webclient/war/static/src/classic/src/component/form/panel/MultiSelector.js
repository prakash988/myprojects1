/**
 * PSAFS MultiSelector
 *
 * @author Sreeraj Rajappan
 * @since 02-08-2018
 */
Ext.define('PSAFS.component.form.panel.MultiSelector', {
	extend: 'BC.component.multiselector.MultiSelector',
	alias: 'widget.psafsMultiSelector',

	requires: [
		'PSAFS.component.form.panel.MultiSelectorSearch'
	],

	title: '',
	minHeight: 26,
	headerPosition: 'right',
	cls: 'pasfs-multi-selector',

	resizable: false,

	search: {
		xtype: 'psafsMultiSelectorSearch'
	},

	privates: {
		onShowSearch: function() {
			this.callParent();
			this.searchPopup.setWidth(350);
		}
	},

	afterComponentLayout: function(width, height, prevWidth, prevHeight) {
		const me = this,
			popup = me.searchPopup;

		me.callParent([width, height, prevWidth, prevHeight]);
	},
});