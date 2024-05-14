package com.liferay.map.openstreetmap.configuration;

import com.liferay.portal.configuration.metatype.annotations.ExtendedObjectClassDefinition;

import aQute.bnd.annotation.metatype.Meta;

@ExtendedObjectClassDefinition(
	category = "maps",
	scope = ExtendedObjectClassDefinition.Scope.SYSTEM
)
@Meta.OCD(
	id = OpenstreetmapProxySystemConfiguration.CONFIGURATION_ID,
	localization = "content/Language",
	name = "openstreetmap"
)
public interface OpenStreetMapSystemConfiguration {

	@Meta.AD(
		deflt = "//{s}.tile.openstreetmap.org/{z}/{x}/{y}.png",
		name = "openstreetmap-tile-uri",
		description = "openstreetmap-tile-uri-description",
		required = false
	)
	String tileURI();
}