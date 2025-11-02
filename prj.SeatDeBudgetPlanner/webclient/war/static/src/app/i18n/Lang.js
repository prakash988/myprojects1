/**
 * This class has originated as a helper for the localization process. The `define` in here solves require issues for the various lang bundles.
 * First, the namespace of `i18n` gets stored into a local variable. The `define` overrides this namespace. Then the namespace gets restored.
 * Make sure you include all requested locale bundles in the `require` directive, starting with the `default` one!
 *
 * @author vivek.gn
 * @since 7/30/2019
 */

SDBP._i18n = SDBP.i18n;

//noinspection MismatchedClassNameInspection,RequiresInspection
Ext.define('SDBP.i18n', {

	// The order is VERY important!
	// - Always make sure all generated files are required before any app components.
	// - The default localization bundle has to be required before any of those more specific.
	requires: [
		'SDBP.lang.default',
		// 'SDBP.lang.de',
		// 'BC.i18n.Localizator'
	]
});

SDBP.i18n = SDBP._i18n || {};
delete SDBP._i18n;

// LOCALIZATION SETUP
// It needs to be done after Ext is loaded but before components are processed.
EXT.i18n.Localizator.initContext('SDBP');
// BC.Locale is rendered into the .jsp
//noinspection JSUnresolvedVariable, JSUnresolvedFunction
EXT.i18n.Localizator.setLocale(EXT.Locale);