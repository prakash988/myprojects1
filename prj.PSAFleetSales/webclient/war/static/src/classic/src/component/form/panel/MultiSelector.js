/**
 * PSAFS MultiSelector
 *
 * @author Sreeraj Rajappan
 * @since 02-08-2018
 */
Ext.define('PSAFS.component.form.panel.MultiSelector', {
	extend: 'BC.component.multiselector.MultiSelector',
	alias: 'widget.psafsMultiSelector',

	title: '',
	minHeight: 24,
	headerPosition: 'right',
	cls: 'pasfs-multi-selector',

	resizable: false,
	search: {
		resizable: false
	}
});