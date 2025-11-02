/**
 * TODO - add description
 *
 * @author petr.darbujan
 * @since 26.01.2018
 */
Ext.define('PSAFS.overrides.Component', {
	override: 'Ext.Component',

	mixins:['PSAFS.mixin.MandantLocalizationMixin']
});