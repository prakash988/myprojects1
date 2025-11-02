/**
 *
 *
 * @author simon.kohout
 * @since 24.01.2020
 */
Ext.define('SDSC.overrides.Component', {
	override: 'Ext.Component',

	setUi: function (ui) {
		this.setUI(ui);
	}
});