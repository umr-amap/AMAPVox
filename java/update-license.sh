#!/bin/bash
#

find . -name "*.java" -type f |
while read file
do
  packmod_line=$(grep -n -e "^package" -e "^module" $file | head -n 1 | cut -d: -f1)
  import_line=$(grep -n "^import" $file | head -n 1 | cut -d: -f1)
  # remove any existing header before the package or module instruction
  if [[ "$packmod_line" -gt "1" ]]; then
    # Use sed to delete lines 1 to $delete_up_to
    delete_up_to=$((packmod_line-1))
    sed -i "1,${delete_up_to}d" "$file"
    echo "Cleaned before package or module: $file"
#  else
#    echo "Skipped before package or module: $file"
  fi
  # remove any existing header between package and import instruction
  start_line=$((packmod_line+1))
  end_line=$((import_line-1))
  if [[ "$end_line" -gt "$start_line" ]]; then
    sed -i -e "${start_line},${end_line}d" -e "${packmod_line}G" "$file"
    echo "Cleaned between package and import: $file"
#  else
#    echo "Skipped after package: $file"
  fi
  # update license
  echo "/**
 * AMAPVox LiDAR voxelization software for ecological and forestry applications.
 * 
 * Website: https://amapvox.org
 * Contact: contact@amapvox.org
 *
 * Copyright (C) IRD (Institut de Recherche pour le Développement), 2015-present,
 * licensed under the EUPL-1.2-or-later.
 *
 * Contributors (alphabetical):
 *   Cécile ANTIN, Yuchen BAI, Nicolas BARBIER, Rémi CRESSON, Jean DAUZAT,
 *   Jean-Baptiste DURAND, Julien HEURTEBIZE, Pol KENNEL, Claudia LAVALLEY,
 *   Olivier MARTIN, François PIMONT, Philippe VERLEY (lead developer),
 *   Grégoire VINCENT (lead scientist)
 *
  * Description:
 *   AMAPVox is an open-source platform to extract ecologically meaningful
 *   information from LiDAR point clouds, particularly in tropical forests.
 *   Features include voxel grid generation, vegetation filtering, LiDAR beam
 *   propagation simulation, and estimation of ecological variables (e.g., PAD,
 *   LAI). Supports terrestrial, aerial, and UAV-based LiDAR data.
 * 
 * License: 
 *   https://interoperable-europe.ec.europa.eu/collection/eupl/eupl-text-eupl-12 
 */" | cat - $file > temp && mv temp $file
  echo "Added license to: $file"
done
